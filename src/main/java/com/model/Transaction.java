package com.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "transaction")
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int transactionId;
	private Customer customers;
	private Date date;
	private String credit;
	private String debit;
	private long currentBalance;
	
	public Transaction() {
		
	}

	

	public Transaction(int transactionId, Customer customers, Date date, String credit, String debit,
			long currentBalance) {
		super();
		this.transactionId = transactionId;
		this.customers = customers;
		this.date = date;
		this.credit = credit;
		this.debit = debit;
		this.currentBalance = currentBalance;
	}

	

	public int getTransactionId() {
		return transactionId;
	}



	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}



	public Customer getCustomers() {
		return customers;
	}

	public void setCustomers(Customer customers) {
		this.customers = customers;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getCredit() {
		return credit;
	}

	public void setCredit(String credit) {
		this.credit = credit;
	}

	public String getDebit() {
		return debit;
	}

	public void setDebit(String debit) {
		this.debit = debit;
	}

	public long getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(long currentBalance) {
		this.currentBalance = currentBalance;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", customers=" + customers + ", date=" + date
				+ ", credit=" + credit + ", debit=" + debit + ", currentBalance=" + currentBalance + "]";
	}
	
	
	

}
