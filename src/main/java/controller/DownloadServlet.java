package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.UploadFile;
import model.bo.UploadFileBO;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Servlet implementation class DownloadServlet
 */
@WebServlet("/DownloadServlet")
public class DownloadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    private UploadFileBO uploadFileBO = new UploadFileBO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Kiểm tra đăng nhập
        HttpSession session = request.getSession(false);
        Integer uid = (session != null) ? (Integer) session.getAttribute("uid") : null;

        if (uid == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Lấy fid từ request
        String fidParam = request.getParameter("fid");
        if (fidParam == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu tham số fid");
            return;
        }

        int fid;
        try {
            fid = Integer.parseInt(fidParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "fid không hợp lệ");
            return;
        }

        // 3. Lấy thông tin file từ DB
        UploadFile uf = uploadFileBO.getFileById(fid);
        if (uf == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy file");
            return;
        }

        // 4. Đảm bảo file thuộc về user hiện tại
        if (uf.getUid() != uid) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền tải file này");
            return;
        }

        // 5. Chỉ cho tải khi trạng thái HOÀN TẤT (2)
        if (uf.getFstatus() != 2) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "File chưa được chuyển đổi xong");
            return;
        }

        // 6. Xác định đường dẫn thực tới file DOCX
        String uploadDir = getServletContext().getRealPath("/uploads");
        File docxFile = new File(uploadDir, uf.getOutputName());

        if (!docxFile.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File DOCX không tồn tại trên server");
            return;
        }

        // 7. Thiết lập header để tải file
        response.setContentType(
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
        );
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=\"" + uf.getOutputName() + "\""
        );
        response.setContentLengthLong(docxFile.length());

        // 8. Gửi dữ liệu file về client
        try (FileInputStream fis = new FileInputStream(docxFile);
             OutputStream os = response.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
        }
    }

}
