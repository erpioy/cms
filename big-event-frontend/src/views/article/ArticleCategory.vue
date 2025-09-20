<script setup>
import { Edit, Delete } from "@element-plus/icons-vue";
import { ElMessage, ElMessageBox } from "element-plus";
import { ref } from "vue";
const categories = ref([]);

// 声明异步函数，获取文章分类
import {
    articleCategoryListService,
    articleCatrgoryAddService,
    articleCatrgoryUpdateService,
    articleCategoryDeleteService,
} from "@/api/article.js";

const articleCategoryList = async () => {
    let result = await articleCategoryListService();
    categories.value = result.data;
};

articleCategoryList();

//控制添加分类弹窗
const dialogVisible = ref(false);

//添加分类数据模型
const categoryModel = ref({
    categoryName: "",
    categoryAlias: "",
});
//添加分类表单校验
const rules = {
    categoryName: [
        { required: true, message: "请输入分类名称", trigger: "blur" },
    ],
    categoryAlias: [
        { required: true, message: "请输入分类别名", trigger: "blur" },
    ],
};

// 调用接口，添加分类表单
const addCategory = async () => {
    // 调用接口
    let result = await articleCatrgoryAddService(categoryModel.value);
    ElMessage.success(result.message ? result.message : "添加成功");

    // 调用获取所有文章分类的函数
    articleCategoryList();
    dialogVisible.value = false;
};

// 点击取消，清空输入的数据
const clearData = () => {
    categoryModel.value = { categoryName: "", categoryAlias: "" };
};

// 定义变量，控制弹窗标题的展示
const title = ref("");

// 显示编辑弹窗
const showDialog = (row) => {
    dialogVisible.value = true;
    title.value = "编辑分类";
    // 数据拷贝
    categoryModel.value.categoryName = row.categoryName;
    categoryModel.value.categoryAlias = row.categoryAlias;
    // 扩展id属性，将来需要传递给后台，完成分类的修改
    categoryModel.value.id = row.id;
};

// 编辑分类
const updateCategory = async () => {
    const result = await articleCatrgoryUpdateService(categoryModel.value);
    ElMessage.success(result.msg ? result.msg : "编辑成功");

    // 调用获取所有文章分类的函数
    articleCategoryList();
    dialogVisible.value = false;
};

// 删除分类
const deleteCategory = (row) => {
    ElMessageBox.confirm(`你确定删除${row.categoryName}分类吗?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
    })
        .then(async () => {
            // 调用接口，删除文章分类
            let result = await articleCategoryDeleteService(row.id);
            ElMessage({
                type: "success",
                message: "删除成功",
            });
            // 刷新列表
            articleCategoryList();
        })
        .catch(() => {
            ElMessage({
                type: "info",
                message: "取消删除",
            });
        });
};
</script>

<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>文章分类</span>
                <div class="extra">
                    <el-button
                        type="primary"
                        @click="
                            dialogVisible = true;
                            title = '添加分类';
                            clearData();
                        "
                        >添加分类</el-button
                    >
                </div>
            </div>
        </template>
        <!-- :data 绑定表格数据源 -->
        <el-table :data="categories" style="width: 100%" stripe>
            <el-table-column label="序号" width="100" type="index">
            </el-table-column>
            <el-table-column
                label="分类名称"
                prop="categoryName"
            ></el-table-column>
            <el-table-column
                label="分类别名"
                prop="categoryAlias"
            ></el-table-column>
            <el-table-column label="操作" width="100">
                <template #default="{ row }">
                    <!-- 表示编辑的那一行的数据 -->
                    <el-button
                        :icon="Edit"
                        circle
                        plain
                        type="primary"
                        @click="showDialog(row)"
                    ></el-button>
                    <el-button
                        :icon="Delete"
                        circle
                        plain
                        type="danger"
                        @click="deleteCategory(row)"
                    ></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="没有数据" />
            </template>
        </el-table>
    </el-card>

    <!-- 添加分类弹窗 -->
    <el-dialog
        v-model="dialogVisible"
        :title="title"
        width="30%"
        :close-on-click-modal="false"
    >
        <el-form
            :model="categoryModel"
            :rules="rules"
            label-width="100px"
            style="padding-right: 30px"
        >
            <el-form-item label="分类名称" prop="categoryName">
                <el-input
                    v-model="categoryModel.categoryName"
                    minlength="1"
                    maxlength="10"
                ></el-input>
            </el-form-item>
            <el-form-item label="分类别名" prop="categoryAlias">
                <el-input
                    v-model="categoryModel.categoryAlias"
                    minlength="1"
                    maxlength="15"
                ></el-input>
            </el-form-item>
        </el-form>
        <template #footer>
            <span class="dialog-footer">
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button
                    type="primary"
                    @click="
                        title == '添加分类' ? addCategory() : updateCategory()
                    "
                >
                    确认
                </el-button>
            </span>
        </template>
    </el-dialog>
</template>

<style lang="scss" scoped>
.page-container {
    min-height: 100%;
    box-sizing: border-box;

    .header {
        display: flex;
        align-items: center;
        justify-content: space-between;
    }
}
</style>
