<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
    rel="stylesheet">
<title>Register</title>
</head>
<body class="bg-light">

    <div class="d-flex justify-content-center align-items-center vh-100">
        <form action="RegisterServlet" method="post"
            class="p-4 shadow rounded bg-white" style="width: 380px;"
            name="registerForm">
            <h3 class="text-center mb-4">Đăng ký tài khoản</h3>

            <%
                String error = (String) request.getAttribute("error");
                String success = (String) request.getAttribute("success");
                if (error != null) {
            %>
                <div class="alert alert-danger py-2"><%= error %></div>
            <%
                } else if (success != null) {
            %>
                <div class="alert alert-success py-2"><%= success %></div>
            <%
                }
            %>

            <div class="mb-3">
                <label for="fullnameID" class="form-label">Họ tên</label>
                <input type="text" class="form-control" id="fullnameID"
                       name="fullname" required>
            </div>

            <div class="mb-3">
                <label for="usernameID" class="form-label">Tài khoản</label>
                <input type="text" class="form-control" id="usernameID"
                       name="username" required>
            </div>

            <div class="mb-3">
                <label for="passwordID" class="form-label">Mật khẩu</label>
                <input type="password" class="form-control" id="passwordID"
                       name="password" required>
            </div>

            <div class="mb-3">
                <label for="confirmID" class="form-label">Nhập lại mật khẩu</label>
                <input type="password" class="form-control" id="confirmID"
                       name="confirmPassword" required>
            </div>

            <button type="submit" class="btn btn-primary w-100 mb-3">
                Đăng ký
            </button>

            <div class="text-center small">
                Đã có tài khoản?
                <a href="login.jsp">Đăng nhập</a>
            </div>
        </form>
    </div>

    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
