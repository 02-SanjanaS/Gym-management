package com.wipro.gym.bean;

import java.util.Date;

public class GymBean {

    private String recordId;
    private String memberName;
    private String membershipType;
    private Date joiningDate;   // ✅ use util.Date
    private int durationMonths;
    private int fees;
    private String remarks;

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public Date getJoiningDate() {      // ✅ util.Date
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {  // ✅ util.Date
        this.joiningDate = joiningDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
