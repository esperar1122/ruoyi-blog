<template>
  <el-row :gutter="20">
    <el-col :sm="3" class="hidden-xs-only" style="opacity:0;">左侧占位</el-col>
    <el-col :xs="24" :sm="18">
      <el-container>
        <!-- 写随笔按钮 -->
        <div class="write-essay-btn-container" v-if="islogin">
          <el-button type="primary" icon="el-icon-edit" @click="showWriteDialog = true">
            写随笔
          </el-button>
        </div>
        <el-timeline class="animate__animated animate__fadeInLeft">
          <el-timeline-item :color="color" v-for="essay in essayList" :key="essay.id" :timestamp="essay.createTime"
            placement="top">
            <el-card
              style="letter-spacing: 1px;border: 1px solid rgba(255,190,23,0.9); background-color: rgba(255,255,255,0.9);box-shadow: 0 0 30px -10px ">
              <h2 v-if="essay.title" style="color: rgba(255,190,23,0.9);">{{essay.title}}</h2>
              <div v-if="essay.contentType ==='1'" class="typo ql-editor" v-html="essay.content"></div>
              <div v-else v-html="essay.content"></div>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </el-container>
    </el-col>
    <el-col :sm="3" class="hidden-xs-only" style="opacity:0;">右侧占位</el-col>
    <!-- 设置底部距离的 -->
    <el-backtop :bottom="60">
          <div
          style="{
            height: 50px;
            width: 50px;
            background-color: rgba(240,239,241,1);
            box-shadow: 0 0 6px rgba(0,0,0, .12);
            text-align: center;
            line-height: 40px;
            border-radius:2px;
            color: #1989fa;
          }"
        >
          <svg-icon icon-class="top" />
        </div>
    </el-backtop>

    <!-- 写随笔弹窗 -->
    <el-dialog
      title="写随笔"
      :visible.sync="showWriteDialog"
      width="80%"
      :close-on-click-modal="false"
      custom-class="write-essay-dialog"
    >
      <el-form :model="essayForm" :rules="essayRules" ref="essayForm" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="essayForm.title" placeholder="请输入随笔标题"></el-input>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <div ref="editor" class="essay-editor"></div>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="essayForm.status">
            <el-radio :label="0">暂存</el-radio>
            <el-radio :label="1">发布</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelWrite">取 消</el-button>
        <el-button type="primary" @click="saveEssay" :loading="saving">保存</el-button>
      </div>
    </el-dialog>
  </el-row>
</template>

<script>
  // import 'cherry-markdown/dist/cherry-markdown.min.css'
//使用prism.js代码高亮
import '@/views/cms/plugins/prism.js'
import '@/views/cms/plugins/prism.css'
  import {
    cmsEssayList,
    addBlog,
  } from "@/api/cms/blog";
  import { getToken } from '@/utils/auth';
  import Quill from 'quill';
  import 'quill/dist/quill.snow.css';

  export default {
    name: 'essay',
    data() {
      return {
        essayList: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          title: null,
          type: 2,
          content: null,
          top: null,
          views: null,
          status: null,
        },
        color: "#ffd04b",
        // 写随笔相关
        showWriteDialog: false,
        islogin: false,
        saving: false,
        essayForm: {
          title: '',
          content: '',
          type: 2,
          contentType: '1',
          status: 0
        },
        essayRules: {
          title: [
            { required: true, message: '请输入随笔标题', trigger: 'blur' },
            { min: 1, max: 100, message: '标题长度在 1 到 100 个字符', trigger: 'blur' }
          ],
          content: [
            { required: true, message: '请输入随笔内容', trigger: 'blur' }
          ]
        },
        quillEditor: null
      }
    },
    created() {
      this.getEssayList()
      this.checkLogin()
    },
    mounted() {
      // 监听对话框打开，初始化编辑器
      this.$watch('showWriteDialog', (newVal) => {
        if (newVal) {
          this.$nextTick(() => {
            this.initEditor()
          })
        } else {
          this.destroyEditor()
        }
      })
    },
    methods: {
      async getEssayList() {
        cmsEssayList(this.queryParams).then(response => {
          this.essayList = response.rows;
        });
      },
      // 检查登录状态
      checkLogin() {
        let token = getToken();
        this.islogin = token != null && token != '';
      },
      // 初始化富文本编辑器
      initEditor() {
        if (this.quillEditor) {
          return;
        }

        this.quillEditor = new Quill(this.$refs.editor, {
          theme: 'snow',
          modules: {
            toolbar: [
              ['bold', 'italic', 'underline', 'strike'],
              ['blockquote', 'code-block'],
              [{ 'header': 1 }, { 'header': 2 }],
              [{ 'list': 'ordered'}, { 'list': 'bullet' }],
              [{ 'script': 'sub'}, { 'script': 'super' }],
              [{ 'indent': '-1'}, { 'indent': '+1' }],
              [{ 'direction': 'rtl' }],
              [{ 'size': ['small', false, 'large', 'huge'] }],
              [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
              [{ 'color': [] }, { 'background': [] }],
              [{ 'font': [] }],
              [{ 'align': [] }],
              ['clean'],
              ['link', 'image', 'video']
            ]
          },
          placeholder: '写下你的思绪...'
        });
      },
      // 销毁编辑器
      destroyEditor() {
        if (this.quillEditor) {
          this.quillEditor = null;
        }
      },
      // 取消写随笔
      cancelWrite() {
        this.showWriteDialog = false;
        this.resetForm();
      },
      // 重置表单
      resetForm() {
        this.essayForm = {
          title: '',
          content: '',
          type: 2,
          contentType: '1',
          status: 0
        };
        if (this.$refs.essayForm) {
          this.$refs.essayForm.resetFields();
        }
      },
      // 保存随笔
      saveEssay() {
        if (this.quillEditor) {
          this.essayForm.content = this.quillEditor.root.innerHTML;
        }

        this.$refs.essayForm.validate((valid) => {
          if (valid) {
            this.saving = true;
            addBlog(this.essayForm).then(response => {
              this.$message.success('随笔保存成功');
              this.showWriteDialog = false;
              this.resetForm();
              this.getEssayList(); // 刷新列表
            }).catch(error => {
              this.$message.error('保存失败：' + (error.message || '未知错误'));
            }).finally(() => {
              this.saving = false;
            });
          }
        });
      }
    }
  }
</script>

<style scoped>
  .el-timeline {
    font: 16px/1.5 'Microsoft Yahei', 'PingFang SC', 'Hiragino Sans GB', sans-serif !important;

    width: 80%;
    margin: 0 auto;
  }

  .el-card {
    border-radius: 20px;
    box-shadow: 0 0 15px 5px white;
  }

  @media screen and (max-width: 768px) {
    .el-timeline {
      width: 98%;
      padding: 2px;
    }

    .el-timeline /deep/ .el-timeline-item__wrapper {
      padding-left: 15px !important;
    }
  }

  /* 写随笔按钮样式 */
  .write-essay-btn-container {
    text-align: right;
    margin-bottom: 20px;
  }

  /* 编辑器样式 */
  .essay-editor {
    height: 300px;
    margin-bottom: 20px;
  }

  .essay-editor /deep/ .ql-toolbar.ql-snow {
    border-radius: 4px 4px 0 0;
    border: 1px solid #dcdfe6;
  }

  .essay-editor /deep/ .ql-container.ql-snow {
    border-radius: 0 0 4px 4px;
    border: 1px solid #dcdfe6;
    border-top: none;
    font-size: 14px;
    line-height: 1.6;
  }

  .essay-editor /deep/ .ql-editor {
    min-height: 250px;
    padding: 12px 15px;
  }

  /* 弹窗样式 */
  .write-essay-dialog /deep/ .el-dialog__body {
    padding: 20px;
  }
</style>
