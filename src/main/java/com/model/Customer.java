package com.model;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int customerID;
	private String password;
	private boolean initialPasswordChange;
	private String email;//user input
	private long phoneNumber;
	private String branch;
	private long amount;//it will for deposite amount, withdrawal
	private String accountType;
	@OneToMany
	private List<Loan> loan;
	@OneToMany
	private List<Transaction> transactions;
	
	public Customer() {
		
	}
	
	public Customer(int customerID, String password, boolean initialPasswordChange, String email, long phoneNumber,
			String branch, long amount, String accountType, List<Loan> loan, List<Transaction> transactions) {
		super();
		this.customerID = customerID;
		this.password = password;
		this.initialPasswordChange = initialPasswordChange;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.branch = branch;
		this.amount = amount;
		this.accountType = accountType;
		this.loan = loan;
		this.transactions = transactions;
	}






	public int getCustomerID() {
		return customerID;
	}

	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isInitialPasswordChange() {
		return initialPasswordChange;
	}

	public void setInitialPasswordChange(boolean initialPasswordChange) {
		this.initialPasswordChange = initialPasswordChange;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public long getAmount() {
		return amount;
	}

	public void setAmount(long amount) {
		this.amount = amount;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public List<Loan> getLoan() {
		return loan;
	}

	public void setLoan(List<Loan> loan) {
		this.loan = loan;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}



	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}



	@Override
	public String toString() {
		return "Customer [customerID=" + customerID + ", password=" + password + ", initialPasswordChange="
				+ initialPasswordChange + ", email=" + email + ", phoneNumber=" + phoneNumber + ", branch=" + branch
				+ ", amount=" + amount + ", accountType=" + accountType + ", loan=" + loan + ", transactions="
				+ transactions + "]";
	}
	

}
