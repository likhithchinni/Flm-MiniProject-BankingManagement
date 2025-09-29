package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "loan")
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int loanId;
	private String approvalStatus;
	
	public Loan() {
		
	}

	public Loan(int loanId, String approvalStatus) {
		super();
		this.loanId = loanId;
		this.approvalStatus = approvalStatus;
	}

	public int getLoanId() {
		return loanId;
	}

	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	
	
	@Override
	public String toString() {
		return "Loan [loanId=" + loanId + ", approvalStatus=" + approvalStatus + "]";
	}
	
	

}
