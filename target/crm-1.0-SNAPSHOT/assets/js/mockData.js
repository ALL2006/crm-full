// 模拟数据集中管理文件 - 方便后续删除
// 登录模拟数据
export const loginMock = {
    code: 200,
    data: {
        no: '',
        name: '',
        role: 0,
        token: '123456'
    }
};

// 仪表盘模拟数据
export const dashboardMock = {
    code: 200,
    data: {
        totalCustomer: 128,
        dealCustomer: 45,
        conversionRate: '35.2%'
    }
};

// 销售人员列表模拟数据
export const salesmanListMock = {
    code: 200,
    data: [
        {
            salesmanId: 1,
            employeeNo: 'admin001',
            salesmanName: '张主管',
            department: '销售部',
            contactPhone: '13800138000',
            roleType: 1,
            accountStatus: 1,
            createTime: '2024-05-01 09:00:00'
        },
        {
            salesmanId: 2,
            employeeNo: 'sales001',
            salesmanName: '李销售',
            department: '销售一部',
            contactPhone: '13800138001',
            roleType: 0,
            accountStatus: 1,
            createTime: '2024-05-02 10:00:00'
        },
        {
            salesmanId: 3,
            employeeNo: 'sales002',
            salesmanName: '王销售',
            department: '销售一部',
            contactPhone: '13800138002',
            roleType: 0,
            accountStatus: 1,
            createTime: '2024-05-03 11:00:00'
        },
        {
            salesmanId: 4,
            employeeNo: 'sales003',
            salesmanName: '刘销售',
            department: '销售二部',
            contactPhone: '13800138003',
            roleType: 0,
            accountStatus: 0,
            createTime: '2024-05-04 14:00:00'
        }
    ]
};

// 客户列表模拟数据
export const customerListMock = {
    code: 200,
    data: [
        {
            customerId: 1,
            customerName: '赵潜在',
            phone: '13900139001',
            customerType: 0,
            sourceChannel: 3,
            salesmanName: '李销售',
            createTime: '2024-06-01 10:00:00'
        },
        {
            customerId: 2,
            customerName: '钱正式',
            phone: '13900139002',
            customerType: 1,
            sourceChannel: 2,
            salesmanName: '李销售',
            createTime: '2024-06-02 11:00:00'
        },
        {
            customerId: 3,
            customerName: '孙忠诚',
            phone: '13900139003',
            customerType: 2,
            sourceChannel: 1,
            salesmanName: '王销售',
            createTime: '2024-06-03 14:00:00'
        }
    ]
};

// 保存客户模拟数据
export const saveCustomerMock = {
    code: 200,
    msg: ''
};

// 删除客户模拟数据
export const deleteCustomerMock = {
    code: 200,
    msg: '删除成功'
};
