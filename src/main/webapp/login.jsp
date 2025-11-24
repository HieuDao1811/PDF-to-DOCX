<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
    rel="stylesheet">
<title>Login</title>
</head>
<body class="bg-light">

    <div class="d-flex justify-content-center align-items-center vh-100">
        <form action="CheckLoginServlet" method="post"
            class="p-4 shadow rounded bg-white" style="width: 350px;"
            name="loginForm">
            <h3 class="text-center mb-4">Đăng nhập</h3>
            <%
                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
                <div class="alert alert-danger py-2">
                    <%= error %>
                </div>
            <%
                }
            %>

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

            <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
            <div class="text-center small mt-3">
			    Chưa có tài khoản?
			    <a href="register.jsp">Đăng ký ngay</a>
			</div>
        </form>
    </div>

    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
