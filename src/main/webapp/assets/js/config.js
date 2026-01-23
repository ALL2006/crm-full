// 设置 axios 基础路径，自动适配部署路径
// 自动检测当前路径并设置 baseURL
if (typeof axios !== 'undefined') {
    // 获取当前应用的基础路径
    // 例如: /crm/login.html -> /crm
    // 例如: /login.html -> /
    var path = window.location.pathname;
    var base = path.substring(0, path.lastIndexOf('/')) || '';
    axios.defaults.baseURL = base;
}
