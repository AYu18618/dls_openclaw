<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="实例ID" prop="instanceId">
        <el-input
          v-model="queryParams.instanceId"
          placeholder="请输入实例ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入订单金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="原价" prop="originalAmount">
        <el-input
          v-model="queryParams.originalAmount"
          placeholder="请输入原价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="折扣金额" prop="discount">
        <el-input
          v-model="queryParams.discount"
          placeholder="请输入折扣金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="平台抽成" prop="platformFee">
        <el-input
          v-model="queryParams.platformFee"
          placeholder="请输入平台抽成"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="推广佣金" prop="affiliateFee">
        <el-input
          v-model="queryParams.affiliateFee"
          placeholder="请输入推广佣金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创作者收益" prop="creatorEarnings">
        <el-input
          v-model="queryParams.creatorEarnings"
          placeholder="请输入创作者收益"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="支付方式" prop="paymentMethod">
        <el-input
          v-model="queryParams.paymentMethod"
          placeholder="请输入支付方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="支付ID" prop="paymentId">
        <el-input
          v-model="queryParams.paymentId"
          placeholder="请输入支付ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="推广链接ID" prop="affiliateLinkId">
        <el-input
          v-model="queryParams.affiliateLinkId"
          placeholder="请输入推广链接ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="支付时间" prop="paidAt">
        <el-date-picker clearable
          v-model="queryParams.paidAt"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择支付时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="退款时间" prop="refundedAt">
        <el-date-picker clearable
          v-model="queryParams.refundedAt"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择退款时间">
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
          v-hasPermi="['system:order:add']"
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
          v-hasPermi="['system:order:edit']"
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
          v-hasPermi="['system:order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="订单ID(UUID)" align="center" prop="id" />
      <el-table-column label="订单号" align="center" prop="orderNo" />
      <el-table-column label="用户ID" align="center" prop="userId" />
      <el-table-column label="实例ID" align="center" prop="instanceId" />
      <el-table-column label="订单金额" align="center" prop="amount" />
      <el-table-column label="原价" align="center" prop="originalAmount" />
      <el-table-column label="折扣金额" align="center" prop="discount" />
      <el-table-column label="平台抽成" align="center" prop="platformFee" />
      <el-table-column label="推广佣金" align="center" prop="affiliateFee" />
      <el-table-column label="创作者收益" align="center" prop="creatorEarnings" />
      <el-table-column label="支付方式" align="center" prop="paymentMethod" />
      <el-table-column label="支付ID" align="center" prop="paymentId" />
      <el-table-column label="状态(PENDING/PAID/FAILED/REFUNDED)" align="center" prop="status" />
      <el-table-column label="推广链接ID" align="center" prop="affiliateLinkId" />
      <el-table-column label="支付时间" align="center" prop="paidAt" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paidAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="退款时间" align="center" prop="refundedAt" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.refundedAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:order:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:order:remove']"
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

    <!-- 添加或修改交易订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="订单号" prop="orderNo">
          <el-input v-model="form.orderNo" placeholder="请输入订单号" />
        </el-form-item>
        <el-form-item label="用户ID" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="实例ID" prop="instanceId">
          <el-input v-model="form.instanceId" placeholder="请输入实例ID" />
        </el-form-item>
        <el-form-item label="订单金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入订单金额" />
        </el-form-item>
        <el-form-item label="原价" prop="originalAmount">
          <el-input v-model="form.originalAmount" placeholder="请输入原价" />
        </el-form-item>
        <el-form-item label="折扣金额" prop="discount">
          <el-input v-model="form.discount" placeholder="请输入折扣金额" />
        </el-form-item>
        <el-form-item label="平台抽成" prop="platformFee">
          <el-input v-model="form.platformFee" placeholder="请输入平台抽成" />
        </el-form-item>
        <el-form-item label="推广佣金" prop="affiliateFee">
          <el-input v-model="form.affiliateFee" placeholder="请输入推广佣金" />
        </el-form-item>
        <el-form-item label="创作者收益" prop="creatorEarnings">
          <el-input v-model="form.creatorEarnings" placeholder="请输入创作者收益" />
        </el-form-item>
        <el-form-item label="支付方式" prop="paymentMethod">
          <el-input v-model="form.paymentMethod" placeholder="请输入支付方式" />
        </el-form-item>
        <el-form-item label="支付ID" prop="paymentId">
          <el-input v-model="form.paymentId" placeholder="请输入支付ID" />
        </el-form-item>
        <el-form-item label="推广链接ID" prop="affiliateLinkId">
          <el-input v-model="form.affiliateLinkId" placeholder="请输入推广链接ID" />
        </el-form-item>
        <el-form-item label="支付时间" prop="paidAt">
          <el-date-picker clearable
            v-model="form.paidAt"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择支付时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="退款时间" prop="refundedAt">
          <el-date-picker clearable
            v-model="form.refundedAt"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择退款时间">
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
import { listOrder, getOrder, delOrder, addOrder, updateOrder } from "@/api/system/order"

export default {
  name: "Order",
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
      // 交易订单表格数据
      orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: null,
        userId: null,
        instanceId: null,
        amount: null,
        originalAmount: null,
        discount: null,
        platformFee: null,
        affiliateFee: null,
        creatorEarnings: null,
        paymentMethod: null,
        paymentId: null,
        status: null,
        affiliateLinkId: null,
        paidAt: null,
        refundedAt: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        orderNo: [
          { required: true, message: "订单号不能为空", trigger: "blur" }
        ],
        userId: [
          { required: true, message: "用户ID不能为空", trigger: "blur" }
        ],
        instanceId: [
          { required: true, message: "实例ID不能为空", trigger: "blur" }
        ],
        amount: [
          { required: true, message: "订单金额不能为空", trigger: "blur" }
        ],
        originalAmount: [
          { required: true, message: "原价不能为空", trigger: "blur" }
        ],
        discount: [
          { required: true, message: "折扣金额不能为空", trigger: "blur" }
        ],
        platformFee: [
          { required: true, message: "平台抽成不能为空", trigger: "blur" }
        ],
        affiliateFee: [
          { required: true, message: "推广佣金不能为空", trigger: "blur" }
        ],
        creatorEarnings: [
          { required: true, message: "创作者收益不能为空", trigger: "blur" }
        ],
        paymentMethod: [
          { required: true, message: "支付方式不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态(PENDING/PAID/FAILED/REFUNDED)不能为空", trigger: "change" }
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
    /** 查询交易订单列表 */
    getList() {
      this.loading = true
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows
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
        orderNo: null,
        userId: null,
        instanceId: null,
        amount: null,
        originalAmount: null,
        discount: null,
        platformFee: null,
        affiliateFee: null,
        creatorEarnings: null,
        paymentMethod: null,
        paymentId: null,
        status: null,
        affiliateLinkId: null,
        paidAt: null,
        refundedAt: null,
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
      this.title = "添加交易订单"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改交易订单"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除交易订单编号为"' + ids + '"的数据项？').then(function() {
        return delOrder(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
