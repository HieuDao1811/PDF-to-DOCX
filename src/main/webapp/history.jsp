<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.bean.UploadFile"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lịch sử chuyển đổi</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

<script>
    // Reload lại trang mỗi 3 giây
    setInterval(function () {
        window.location.reload();
    }, 2000);
</script>

	<!-- NAVBAR -->
	<nav class="navbar navbar-expand-lg bg-body-tertiary shadow-sm">
		<div class="container-fluid">
			<a class="navbar-brand fw-bold" href="home.jsp">PDF2DOCX</a>

			<div class="collapse navbar-collapse">
				<div class="navbar-nav ms-auto">
					<a class="nav-link" href="home.jsp">Trang chủ</a> <a
						class="nav-link active" aria-current="page" href="HistoryServlet">Lịch
						sử</a> <a class="nav-link text-danger" href="LogoutServlet">Đăng
						xuất</a>
				</div>
			</div>
		</div>
	</nav>

	<div class="container py-4">
		<h3 class="mb-4">Lịch sử chuyển đổi</h3>

		<%
		List<UploadFile> histories = (List<UploadFile>) request.getAttribute("histories");

		if (histories == null || histories.isEmpty()) {
		%>
		<div class="alert alert-info">Bạn chưa có lịch sử chuyển đổi
			nào.</div>
		<%
		} else {
		%>

		<div class="table-responsive">
			<table class="table table-bordered table-hover align-middle">
				<thead class="table-light">
					<tr>
						<th>#</th>
						<th>File gốc</th>
						<th>File đã chuyển</th>
						<th>Trạng thái</th>
						<th>Thời gian</th>
						<th>Tải xuống</th>
					</tr>
				</thead>

				<tbody>
					<%
					for (int i = 0; i < histories.size(); i++) {
						UploadFile uf = histories.get(i);

						String statusText = "Không rõ";
						String statusClass = "bg-secondary";

						if (uf.getFstatus() == 0) {
							statusText = "Chờ xử lý";
							statusClass = "bg-secondary";
						} else if (uf.getFstatus() == 1) {
							statusText = "Đang xử lý";
							statusClass = "bg-warning text-dark";
						} else if (uf.getFstatus() == 2) {
							statusText = "Hoàn tất";
							statusClass = "bg-success";
						} else if (uf.getFstatus() == 3) {
							statusText = "Lỗi";
							statusClass = "bg-danger";
						}
					%>
					<tr>
						<td><%=(i + 1)%></td>
						<td><%=uf.getFname()%></td>
						<td><%=uf.getOutputName()%></td>
						<td><span class="badge <%=statusClass%>"> <%=statusText%>
						</span></td>
						<td><%=uf.getCreatedAt()%></td>
						<td>
							<%
							if (uf.getFstatus() == 2) {
							%> <a
							href="DownloadServlet?fid=<%=uf.getFid()%>"
							class="btn btn-sm btn-primary"> Tải DOCX </a> <%
							 } else {
 							%> <span
							class="text-muted">Chưa có file</span> <%
 							}
 							%>

						</td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
		</div>

		<%
		} // end else
		%>
	</div>

</body>
</html>
