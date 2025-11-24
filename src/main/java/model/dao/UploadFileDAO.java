package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Util.JDBCUtil;
import model.bean.UploadFile;

public class UploadFileDAO {
	public void upload(int uid, String fname, String outputName) {
		String sql = "INSERT INTO uploadfile(uid, fname, output_name, fstatus) VALUES (?, ?, ?, 0)";

		try {
			Connection conn = JDBCUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setInt(1, uid);
			ps.setString(2, fname);
			ps.setString(3, outputName);

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<UploadFile> getFileByUser(int uid) {
		List<UploadFile> list = new ArrayList<>();
		String sql = "SELECT * FROM uploadfile WHERE uid = ? ORDER BY created_at DESC";

		try {
			Connection conn = JDBCUtil.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setInt(1, uid);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				UploadFile uf = new UploadFile();
				uf.setFid(rs.getInt("fid"));
				uf.setUid(rs.getInt("uid"));
				uf.setFname(rs.getString("fname"));
				uf.setOutputName(rs.getString("output_name"));
				uf.setFstatus(rs.getInt("fstatus"));
				uf.setCreatedAt(rs.getTimestamp("created_at"));
				list.add(uf);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public UploadFile getNextPendingJob() {
		String sql = "SELECT * FROM uploadfile WHERE fstatus = 0 ORDER BY created_at LIMIT 1";
		try (Connection conn = JDBCUtil.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				UploadFile uf = new UploadFile();
				uf.setFid(rs.getInt("fid"));
				uf.setUid(rs.getInt("uid"));
				uf.setFname(rs.getString("fname"));
				uf.setOutputName(rs.getString("output_name"));
				uf.setFstatus(rs.getInt("fstatus"));
				uf.setCreatedAt(rs.getTimestamp("created_at"));
				return uf;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public void updateStatus(int fid, int status) {
		String sql = "UPDATE uploadfile SET fstatus = ? WHERE fid = ?";
		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, status);
			ps.setInt(2, fid);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<UploadFile> getPendingJobs() {
		List<UploadFile> list = new ArrayList<>();
		String sql = "SELECT fid, uid, fname, output_name, fstatus, created_at "
				+ "FROM upload_files WHERE fstatus = 0";

		try (Connection conn = JDBCUtil.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				UploadFile uf = new UploadFile();
				uf.setFid(rs.getInt("fid"));
				uf.setUid(rs.getInt("uid"));
				uf.setFname(rs.getString("fname"));
				uf.setOutputName(rs.getString("output_name"));
				uf.setFstatus(rs.getInt("fstatus"));
				uf.setCreatedAt(rs.getTimestamp("created_at"));
				list.add(uf);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public UploadFile getFileById(int fid) {
		String sql = "SELECT * FROM uploadfile WHERE fid = ?";
		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, fid);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					UploadFile uf = new UploadFile();
					uf.setFid(rs.getInt("fid"));
					uf.setUid(rs.getInt("uid"));
					uf.setFname(rs.getString("fname"));
					uf.setOutputName(rs.getString("output_name"));
					uf.setFstatus(rs.getInt("fstatus"));
					uf.setCreatedAt(rs.getTimestamp("created_at"));
					return uf;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
