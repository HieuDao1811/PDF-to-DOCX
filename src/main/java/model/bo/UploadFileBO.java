package model.bo;

import java.util.List;

import model.bean.UploadFile;
import model.dao.UploadFileDAO;

public class UploadFileBO {
	private UploadFileDAO uploadFileDAO = new UploadFileDAO();
	
	public void upload(int uid, String fname, String outputName) {
		uploadFileDAO.upload(uid, fname, outputName);
	}
	
	public List<UploadFile> getFileByUser(int uid) {
		return uploadFileDAO.getFileByUser(uid);
	}

	public List<UploadFile> getPendingJobs() {
		return uploadFileDAO.getPendingJobs();
	}
	
	public UploadFile getFileById(int fid) {
	    return uploadFileDAO.getFileById(fid);
	}
	
	public void updateStatus(int fid, int status) {
		uploadFileDAO.updateStatus(fid, status);
	}

	public UploadFile getNextPendingJob() {
		return uploadFileDAO.getNextPendingJob();
	}
}
