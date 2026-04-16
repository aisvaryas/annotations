package com.example.demo;

public class Department {
    private int deptid;
    private String dname;
    private Employee emp1;
    public int getDeptid() {
        return deptid;
    }
    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }
    public String getDname() {
        return dname;
    }
    public void setDname(String dname) {
        this.dname = dname;
    }
    public Employee getEmp1() {
        return emp1;
    }
    public void setEmp1(Employee emp1) {
        this.emp1 = emp1;
    }
    @Override
    public String toString() {
        return "Department [deptid=" + deptid + ", dname=" + dname + ", emp1=" + emp1 + "]";
    }

    
    
}
