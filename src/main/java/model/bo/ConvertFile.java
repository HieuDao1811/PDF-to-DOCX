package model.bo;

import model.bean.UploadFile;
import model.bo.UploadFileBO;

import com.aspose.pdf.Document;
import com.aspose.pdf.SaveFormat;

public class ConvertFile implements Runnable {
	private volatile boolean running = true;
	private String uploadDir; // đường dẫn thư mục /uploads trong server
	private UploadFileBO uploadFileBO = new UploadFileBO();

	public ConvertFile(String uploadDir) {
        this.uploadDir = uploadDir;
    }

	public void stop() {
		running = false;
	}

	@Override
	public void run() {

		while (running) {
			try {
				// Lấy 1 job đang chờ
				UploadFile job = uploadFileBO.getNextPendingJob();

				if (job != null) {
					int fid = job.getFid();
					uploadFileBO.updateStatus(fid, 1); // 1 = processing

					String pdfPath = uploadDir + "/" + job.getFname();
					String docxPath = uploadDir + "/" + job.getOutputName();

					try {
						// Aspose PDF convert
						Document pdfDoc = new Document(pdfPath);
						pdfDoc.save(docxPath, SaveFormat.DocX);

						uploadFileBO.updateStatus(fid, 2); // done
					} catch (Exception ex) {
						ex.printStackTrace();
						uploadFileBO.updateStatus(fid, 3); // error
					}
				} else {
					Thread.sleep(5000);
				}

			} catch (Exception e) {
				e.printStackTrace();
				try {
					Thread.sleep(5000);
				} catch (InterruptedException ie) {
					
				}
			}
		}
	}
}
