<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="URL友好标识" prop="slug">
        <el-input
          v-model="queryParams.slug"
          placeholder="请输入URL友好标识"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="配置文件URL" prop="fileUrl">
        <el-input
          v-model="queryParams.fileUrl"
          placeholder="请输入配置文件URL"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="文件大小" prop="fileSize">
        <el-input
          v-model="queryParams.fileSize"
          placeholder="请输入文件大小"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类" prop="category">
        <el-input
          v-model="queryParams.category"
          placeholder="请输入分类"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="价格" prop="price">
        <el-input
          v-model="queryParams.price"
          placeholder="请输入价格"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="原价" prop="originalPrice">
        <el-input
          v-model="queryParams.originalPrice"
          placeholder="请输入原价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拒绝原因" prop="rejectReason">
        <el-input
          v-model="queryParams.rejectReason"
          placeholder="请输入拒绝原因"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="浏览量" prop="viewCount">
        <el-input
          v-model="queryParams.viewCount"
          placeholder="请输入浏览量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="购买量" prop="purchaseCount">
        <el-input
          v-model="queryParams.purchaseCount"
          placeholder="请输入购买量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收藏量" prop="favoriteCount">
        <el-input
          v-model="queryParams.favoriteCount"
          placeholder="请输入收藏量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评分" prop="rating">
        <el-input
          v-model="queryParams.rating"
          placeholder="请输入评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价数" prop="reviewCount">
        <el-input
          v-model="queryParams.reviewCount"
          placeholder="请输入评价数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创作者ID" prop="creatorId">
        <el-input
          v-model="queryParams.creatorId"
          placeholder="请输入创作者ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发布时间" prop="publishedAt">
        <el-date-picker clearable
          v-model="queryParams.publishedAt"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择发布时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:instance:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:instance:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:instance:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:instance:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="instanceList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="实例ID(UUID)" align="center" prop="id" />
      <el-table-column label="标题" align="center" prop="title" />
      <el-table-column label="URL友好标识" align="center" prop="slug" />
      <el-table-column label="简介" align="center" prop="description" />
      <el-table-column label="详细介绍" align="center" prop="content" />
      <el-table-column label="封面图URL" align="center" prop="coverImage" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.coverImage" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="预览图URL数组" align="center" prop="previewImages" />
      <el-table-column label="配置文件URL" align="center" prop="fileUrl" />
      <el-table-column label="文件大小" align="center" prop="fileSize" />
      <el-table-column label="分类" align="center" prop="category" />
      <el-table-column label="价格" align="center" prop="price" />
      <el-table-column label="原价" align="center" prop="originalPrice" />
      <el-table-column label="状态(PENDING/APPROVED/REJECTED/ARCHIVED)" align="center" prop="status" />
      <el-table-column label="拒绝原因" align="center" prop="rejectReason" />
      <el-table-column label="浏览量" align="center" prop="viewCount" />
      <el-table-column label="购买量" align="center" prop="purchaseCount" />
      <el-table-column label="收藏量" align="center" prop="favoriteCount" />
      <el-table-column label="评分" align="center" prop="rating" />
      <el-table-column label="评价数" align="center" prop="reviewCount" />
      <el-table-column label="创作者ID" align="center" prop="creatorId" />
      <el-table-column label="发布时间" align="center" prop="publishedAt" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishedAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:instance:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:instance:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改实例信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="URL友好标识" prop="slug">
          <el-input v-model="form.slug" placeholder="请输入URL友好标识" />
        </el-form-item>
        <el-form-item label="简介" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="详细介绍">
          <editor v-model="form.content" :min-height="192"/>
        </el-form-item>
        <el-form-item label="封面图URL" prop="coverImage">
          <image-upload v-model="form.coverImage"/>
        </el-form-item>
        <el-form-item label="配置文件URL" prop="fileUrl">
          <el-input v-model="form.fileUrl" placeholder="请输入配置文件URL" />
        </el-form-item>
        <el-form-item label="文件大小" prop="fileSize">
          <el-input v-model="form.fileSize" placeholder="请输入文件大小" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-input v-model="form.category" placeholder="请输入分类" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input v-model="form.price" placeholder="请输入价格" />
        </el-form-item>
        <el-form-item label="原价" prop="originalPrice">
          <el-input v-model="form.originalPrice" placeholder="请输入原价" />
        </el-form-item>
        <el-form-item label="拒绝原因" prop="rejectReason">
          <el-input v-model="form.rejectReason" placeholder="请输入拒绝原因" />
        </el-form-item>
        <el-form-item label="浏览量" prop="viewCount">
          <el-input v-model="form.viewCount" placeholder="请输入浏览量" />
        </el-form-item>
        <el-form-item label="购买量" prop="purchaseCount">
          <el-input v-model="form.purchaseCount" placeholder="请输入购买量" />
        </el-form-item>
        <el-form-item label="收藏量" prop="favoriteCount">
          <el-input v-model="form.favoriteCount" placeholder="请输入收藏量" />
        </el-form-item>
        <el-form-item label="评分" prop="rating">
          <el-input v-model="form.rating" placeholder="请输入评分" />
        </el-form-item>
        <el-form-item label="评价数" prop="reviewCount">
          <el-input v-model="form.reviewCount" placeholder="请输入评价数" />
        </el-form-item>
        <el-form-item label="创作者ID" prop="creatorId">
          <el-input v-model="form.creatorId" placeholder="请输入创作者ID" />
        </el-form-item>
        <el-form-item label="发布时间" prop="publishedAt">
          <el-date-picker clearable
            v-model="form.publishedAt"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择发布时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listInstance, getInstance, delInstance, addInstance, updateInstance } from "@/api/system/instance"

export default {
  name: "Instance",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 实例信息表格数据
      instanceList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        slug: null,
        description: null,
        content: null,
        coverImage: null,
        previewImages: null,
        fileUrl: null,
        fileSize: null,
        category: null,
        price: null,
        originalPrice: null,
        status: null,
        rejectReason: null,
        viewCount: null,
        purchaseCount: null,
        favoriteCount: null,
        rating: null,
        reviewCount: null,
        creatorId: null,
        publishedAt: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        title: [
          { required: true, message: "标题不能为空", trigger: "blur" }
        ],
        slug: [
          { required: true, message: "URL友好标识不能为空", trigger: "blur" }
        ],
        description: [
          { required: true, message: "简介不能为空", trigger: "blur" }
        ],
        content: [
          { required: true, message: "详细介绍不能为空", trigger: "blur" }
        ],
        coverImage: [
          { required: true, message: "封面图URL不能为空", trigger: "blur" }
        ],
        fileUrl: [
          { required: true, message: "配置文件URL不能为空", trigger: "blur" }
        ],
        fileSize: [
          { required: true, message: "文件大小不能为空", trigger: "blur" }
        ],
        category: [
          { required: true, message: "分类不能为空", trigger: "blur" }
        ],
        price: [
          { required: true, message: "价格不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态(PENDING/APPROVED/REJECTED/ARCHIVED)不能为空", trigger: "change" }
        ],
        viewCount: [
          { required: true, message: "浏览量不能为空", trigger: "blur" }
        ],
        purchaseCount: [
          { required: true, message: "购买量不能为空", trigger: "blur" }
        ],
        favoriteCount: [
          { required: true, message: "收藏量不能为空", trigger: "blur" }
        ],
        rating: [
          { required: true, message: "评分不能为空", trigger: "blur" }
        ],
        reviewCount: [
          { required: true, message: "评价数不能为空", trigger: "blur" }
        ],
        creatorId: [
          { required: true, message: "创作者ID不能为空", trigger: "blur" }
        ],
        createTime: [
          { required: true, message: "创建时间不能为空", trigger: "blur" }
        ],
        updateTime: [
          { required: true, message: "更新时间不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询实例信息列表 */
    getList() {
      this.loading = true
      listInstance(this.queryParams).then(response => {
        this.instanceList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        title: null,
        slug: null,
        description: null,
        content: null,
        coverImage: null,
        previewImages: null,
        fileUrl: null,
        fileSize: null,
        category: null,
        price: null,
        originalPrice: null,
        status: null,
        rejectReason: null,
        viewCount: null,
        purchaseCount: null,
        favoriteCount: null,
        rating: null,
        reviewCount: null,
        creatorId: null,
        publishedAt: null,
        createTime: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加实例信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getInstance(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改实例信息"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateInstance(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addInstance(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除实例信息编号为"' + ids + '"的数据项？').then(function() {
        return delInstance(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/instance/export', {
        ...this.queryParams
      }, `instance_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
