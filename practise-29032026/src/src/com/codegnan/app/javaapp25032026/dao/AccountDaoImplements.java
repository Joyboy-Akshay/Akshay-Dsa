package com.codegnan.app.javaapp25032026.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.codegnan.app.javaapp25032026.entity.Account;
import com.codegnan.app.javaapp25032026.entity.Kyc;


public  class AccountDaoImplements implements AccountDao {

	@Override
	public Account getAccountByAccountNumber(int accountNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		Account account= null;
		
		String sql = "SELECT * FROM account WHERE account_number=";
		sql+=accountNumber;
		
		
		try {
			ResultSet resultSet = dbStmt.executeQuery(sql);
			if(resultSet.next()) {
				 account = new Account();
				
				account.setAccount_id(resultSet.getInt("account_id"));
				account.setAccount_number(resultSet.getInt("account_number"));
				account.setHolder_name(resultSet.getString("holder_name"));
				account.setAccount_type(resultSet.getString("account_type"));
				
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		try {
			if(dbStmt!=null) {
				dbStmt.close();
			}
			
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		try {
			if(dbConn!=null) {
				dbConn.close();
			}
			
			
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return account;
	}

	@Override
	public Kyc getAccountKycByAccountNumber(int accountNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		Kyc kyc= null;
		
		String sql = "SELECT * account a JOIN kyc k  ";
		sql+="ON a.account_id=k.account_id" ;
		sql+="WHERE account_number=";
		sql+=accountNumber;
		
		
		try {
			ResultSet resultSet = dbStmt.executeQuery(sql);
			if(resultSet.next()) {
				 kyc = new Kyc();
				
				kyc.setAccount_id(resultSet.getInt("account_id"));
				kyc.setPan_number(resultSet.getString("pan_number"));
				kyc.setAadhar_number(resultSet.getString("aadhar_number"));
				
				
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		try {
			if(dbStmt!=null) {
				dbStmt.close();
			}
			
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		try {
			if(dbConn!=null) {
				dbConn.close();
			}
			
			
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return kyc;
	}

	@Override
	public Map<Account, Kyc> getAccountAndKycByAccountNumber(int accountNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		
		String sql = "SELECT a.account_id,a.account_number,a.holder_name,a.account_type,k.account_id,"
				+ "k.aadhar_number,k.pan_number ";
		sql+="FROM account a INNER JOIN kyc k ON a.account_id=k.account_id WHERE account_number="+accountNumber;
		
		ResultSet resultSet = null;
		Map<Account, Kyc> map = null;
		
		try {
			resultSet=dbStmt.executeQuery(sql);
			if(resultSet!=null) {
				map = new HashMap<Account, Kyc>();
				Account account = new Account();
				Kyc kyc= new Kyc();
				
				account.setAccount_id(resultSet.getInt(1));
				account.setAccount_number(resultSet.getInt(2));
				account.setHolder_name(resultSet.getString(3));
				account.setAccount_type(resultSet.getString(4));
				
				kyc.setAccount_id(resultSet.getInt(1));
				kyc.setAadhar_number(resultSet.getString(2));
				kyc.setPan_number(resultSet.getString(3));
				
				map.put(account, kyc);
			}
		}catch(SQLException sqlException) {
			sqlException.printStackTrace();
		}
		finally {
			if(resultSet!=null) {
				DatabaseUtility.closeResultSet(resultSet);
				
			if(dbStmt!=null) {
				DatabaseUtility.closeStatement(dbStmt);
			}	
			}
			if(dbConn!=null) {
				DatabaseUtility.closeConnection(dbConn);
			}
		}
		return map;
		
	}

	@Override
	public Map<Account, Kyc> getAllAccountsAndKycs() {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		
		String sql="SELECT a.account_id,a.account_number,a.holder_name,a.account_type,"
				+ "k.account_id,k.aadhar_number,k.pan_number"
				+ "FROM account a INNER JOIN kyc k ON a.account_id=k.account_id ";
		
		ResultSet resultSet = null;
		Map<Account, Kyc> map = null;
		
		try {
			resultSet=dbStmt.executeQuery(sql);
			if(resultSet!=null) {
				map = new HashMap<Account, Kyc>();
				Account account = new Account();
				Kyc kyc = new Kyc();
				
				account.setAccount_id(resultSet.getInt(1));
				account.setAccount_number(resultSet.getInt(2));
				account.setHolder_name(resultSet.getString(3));
				account.setAccount_type(resultSet.getString(4));
				
				kyc.setAccount_id(resultSet.getInt(1));
				kyc.setAadhar_number(resultSet.getString(2));
				kyc.setPan_number(resultSet.getString(3));
				
				map.put(account, kyc);
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(dbStmt);
			DatabaseUtility.closeConnection(dbConn);
		}
	
		return map;
		
	}

	@Override
	public List<Account> getAllAccounts() {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		
		String sql= "SELECT account_id,account_number,holder_name,account_type FROM account";
				
		ResultSet resultSet= null;
		List<Account> list = null;
		Account account = null;
		
		try {
			resultSet=dbStmt.executeQuery(sql);
			while(resultSet.next()) {
				list= new ArrayList<Account>();	
				account = new Account();
				
				account.setAccount_id(resultSet.getInt(1));
				account.setAccount_number(resultSet.getInt(2));
				account.setHolder_name(resultSet.getString(3));
				account.setAccount_type(resultSet.getString(4));
				
				list.add(account);
				
			}
			
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(dbStmt);
			DatabaseUtility.closeConnection(dbConn);
		}
	
		return list;
	}

	@Override
	public List<Kyc> getAllKycs() {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		
		String sql= "SELECT account_id,aadhar_number,pan_number FROM kyc";
				
		ResultSet resultSet= null;
		List<Kyc> list = null;
		Kyc kyc = null;
		
		try {
			resultSet=dbStmt.executeQuery(sql);
			while(resultSet.next()) {
				list= new ArrayList<Kyc>();	
				kyc = new Kyc();
				
				kyc.setAccount_id(resultSet.getInt(1));
				kyc.setAadhar_number(resultSet.getString(2));
				kyc.setPan_number(resultSet.getString(3));
				
				
				list.add(kyc);
				
			}
			
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeResultSet(resultSet);
			DatabaseUtility.closeStatement(dbStmt);
			DatabaseUtility.closeConnection(dbConn);
		}
	
		return list;
	}

	@Override
	public boolean saveAccount(Account account, Kyc kyc) {
		boolean isSaved=false;
		Connection dbConn =null;
		Statement dbStmt = null;
		System.out.println("Inside saveAccount method");
		
		try {
		DatabaseUtility.loadDriverClass();
		 dbConn =DatabaseUtility.createConnection();
		dbConn.setAutoCommit(false);
		dbStmt = DatabaseUtility.createStatement(dbConn);		
		
		String sql ="INSERT INTO account(account_id, account_number, holder_name, account_type) VALUES (";
		sql+=account.getAccount_id()+","+account.getAccount_number();
		sql+=",'"+account.getHolder_name()+"', '"+account.getAccount_type()+"'";
		sql+=")";
		
		
			int noOfRowsaffected = dbStmt.executeUpdate(sql);
			if(noOfRowsaffected!=0) {
				sql ="INSERT INTO kyc(account_id, aadhaar_number, pan_number)  VALUES (";
				sql+=account.getAccount_id();
				sql+=",'"+kyc.getAadhar_number()+"', '"+kyc.getPan_number()+"'";
				sql+=")";
				noOfRowsaffected=dbStmt.executeUpdate(sql);
				if(noOfRowsaffected!=0) {
					isSaved=true;
					dbConn.commit();
				}
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
			try {
				dbConn.rollback();
			}catch (SQLException sqlException2) {
				sqlException2.printStackTrace();
			}
		}finally {
			DatabaseUtility.closeStatement(dbStmt);
			DatabaseUtility.closeConnection(dbConn);
		}
	
		return isSaved;
	}

	@Override
	public boolean updatePanInformationByAccountNumber(int accountNumber, String panNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		boolean isUpdated = false;
		String sql= "UPDATE kyc SET pan_number = '";
		sql+=panNumber+"'";
		sql+="WHERE account_id= (SELECT account_id FROM account WHERE account_number ="+accountNumber+")";
		
		try {
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				isUpdated=true;
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeConnection(dbConn);
			DatabaseUtility.closeStatement(dbStmt);
		}
		return isUpdated;
	}

	@Override
	public boolean updateAadhaarInformationByAccountNUmber(int accountNumber, String aadhaarNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		boolean isUpdated = false;
		String sql= "UPDATE kyc SET aadhar_number = '";
		sql+=aadhaarNumber+"'";
		sql+="WHERE account_id= (SELECT account_id FROM account WHERE account_number ="+accountNumber+")";
		
		try {
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				isUpdated=true;
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeConnection(dbConn);
			DatabaseUtility.closeStatement(dbStmt);
		}
		return isUpdated;
	}

	@Override
	public boolean updateKycInformationByAccountNumber(int accountNumber, String panNumber, String aadhaarNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		boolean isUpdated = false;
		String sql= "UPDATE kyc SET pan_number = '"+panNumber+"', aadhar_number= '"+aadhaarNumber+"' ";
		
		sql+="WHERE account_id= (SELECT account_id FROM account WHERE account_number ="+accountNumber+")" ;
		
		try {
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				isUpdated=true;
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeConnection(dbConn);
			DatabaseUtility.closeStatement(dbStmt);
		}
		return isUpdated;
		
	}

	@Override
	public boolean updateAccountNumber(int existingAccountNumber, int newAccountNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		boolean isUpdated = false;
		String sql= "UPDATE account SET account_number = ";
		sql+=newAccountNumber;
		sql+=" WHERE account_number= "+existingAccountNumber;
		
		try {
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				isUpdated=true;
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeConnection(dbConn);
			DatabaseUtility.closeStatement(dbStmt);
		}
		return isUpdated;
		
	}

	@Override
	public boolean removeAccount(int accountNumber) {
		DatabaseUtility.loadDriverClass();
		Connection dbConn =DatabaseUtility.createConnection();
		Statement dbStmt = DatabaseUtility.createStatement(dbConn);
		boolean isUpdated = false;
		String sql= "DELETE FROM account WHERE account_number = ";
		sql+=accountNumber;
		
		
		try {
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				isUpdated=true;
			}
		}catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}finally {
			DatabaseUtility.closeConnection(dbConn);
			DatabaseUtility.closeStatement(dbStmt);
		}
		return isUpdated;
	}
	
	
	
	

}
