package com.mvc.model;

public class Account {

    private String acctId;
    private String acctName;

    // getter & setter
    public String getAcctId() {
        return acctId;
    }

    public void setAcctId(String acctId) {
        this.acctId = acctId;
    }

    public String getAcctName() {
        return acctName;
    }

    public void setAcctName(String acctName) {
        this.acctName = acctName;
    }

	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Account [acctId=" + acctId + ", acctName=" + acctName + ", getAcctId()=" + getAcctId()
				+ ", getAcctName()=" + getAcctName() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	public Account(String acctId, String acctName) {
		super();
		this.acctId = acctId;
		this.acctName = acctName;
	}
    
    
}
