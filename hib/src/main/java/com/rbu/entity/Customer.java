package com.rbu.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_table")
public class Customer {
	
	
	@Column(name = "cust_id")
    private int custId;
	
    @Column(name = "cust_name", length = 50, nullable = false)
    private String custName;
    
    @Column(name = "credit_limit")    
    private int crlimit;
    
    
    public Customer() {

    }

    
    public Customer(int custId, String custName, int crlimit) {
        super();
        this.custId = custId;
        this.custName = custName;
        this.crlimit = crlimit;
    }

    @Id
    public int getCustId() {
        return custId;
    }
    public void setCustId(int custId) {
        this.custId = custId;
    }
    public String getCustName() {
        return custName;
    }
    public void setCustName(String custName) {
        this.custName = custName;
    }
    public int getCrlimit() {
        return crlimit;
    }

    public void setCrlimit(int crlimit) {
        this.crlimit = crlimit;
    }

    @Override
    public String toString() {
        return "Customer [custId=" + custId + 
               ", custName=" + custName + 
               ", crlimit=" + crlimit + "]";
    }
}