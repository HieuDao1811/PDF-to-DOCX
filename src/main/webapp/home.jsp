<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>PDF to DOCX - Home</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: #f8f9fa;
}

.hero-box {
	background: white;
	padding: 50px;
	border-radius: 20px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

.upload-btn {
	position: relative;
	overflow: hidden;
	cursor: pointer;
}

.upload-btn input[type="file"] {
	position: absolute;
	left: 0;
	top: 0;
	opacity: 0;
	height: 100%;
	width: 100%;
	cursor: pointer;
}
</style>

</head>

<%
if (session == null || session.getAttribute("uid") == null) {
	response.sendRedirect("login.jsp");
	return;
}
String fullname = (String) session.getAttribute("fullname");
String uploadError = (String) request.getAttribute("error");
%>

<body>
<script>
document.addEventListener('DOMContentLoaded', function () {
    const fileInput = document.querySelector('input[name="filePDF"]');
    const fileLabelText = document.getElementById('fileLabelText');
    const fileNameDisplay = document.getElementById('fileNameDisplay');

    fileInput.addEventListener('change', function () {
        if (this.files && this.files.length > 0) {
            const name = this.files[0].name;
            // Đổi chữ trên nút
            fileLabelText.textContent = "📄 " + name;
            // Hiển thị thêm bên dưới
            fileNameDisplay.textContent = "Đã chọn: " + name;
        } else {
            fileLabelText.textContent = "📄 Chọn tệp PDF";
            fileNameDisplay.textContent = "Chưa có file nào được chọn.";
        }
    });
});
</script>

	<!-- NAVBAR -->
	<nav class="navbar navbar-expand-lg bg-white shadow-sm py-3">
		<div class="container-fluid">
			<a class="navbar-brand fw-bold fs-4 text-primary" href="home.jsp">PDF2DOCX</a>

			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNavAltMarkup">
				<span class="navbar-toggler-icon"></span>
			</button>

			<div class="collapse navbar-collapse" id="navbarNavAltMarkup">
				<div class="navbar-nav ms-auto">
					<span class="navbar-text me-3"> Xin chào, <b><%=fullname%></b>
					</span> <a class="nav-link active" href="home.jsp">Trang chủ</a> <a
						class="nav-link" href="HistoryServlet">Lịch sử</a> <a
						class="nav-link text-danger" href="LogoutServlet">Đăng xuất</a>
				</div>
			</div>
		</div>
	</nav>

	<!-- MAIN CONTENT -->
	<div class="container mt-5">
		<div class="row justify-content-center">
			<div class="col-md-8">

				<div class="hero-box text-center">
					<h1 class="fw-bold mb-3">Chuyển đổi PDF sang DOCX</h1>
					<p class="text-muted mb-4 fs-5">
						Hệ thống giúp bạn chuyển đổi file PDF sang Word (.docx) nhanh
						chóng. Mỗi yêu cầu sẽ được xử lý ở chế độ nền và bạn có thể xem
						kết quả trong mục <b>Lịch sử</b>.
					</p>

					<!-- Thông báo lỗi upload -->
					<%
					if (uploadError != null) {
					%>
					<div class="alert alert-danger py-2">
						<%=uploadError%>
					</div>
					<%
					}
					%>

					<!-- FORM UPLOAD -->
					<form action="UploadFileServlet" method="post"
						enctype="multipart/form-data"
						class="mt-3 d-flex justify-content-center align-items-center flex-wrap gap-3">

						<label class="btn btn-primary btn-lg upload-btn px-4 mb-0">
							<span id="fileLabelText">📄 Chọn tệp PDF</span> <input type="file" name="filePDF"
							accept=".pdf,application/pdf" required />
						</label>

						<button type="submit" class="btn btn-success btn-lg">Gửi
						</button>
					</form>
					<p id="fileNameDisplay" class="text-muted mt-2 mb-0 small">
						Chưa có file nào được chọn.</p>

					<p class="text-muted mt-3 mb-0 small">
						Chỉ chấp nhận file <b>.pdf</b>.
					</p>
				</div>

			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
