package org.example.chainofresponsibility;

public class Issue {
    private String status;
    private String priority;

    public Issue(String priority, String status) {
        this.priority = priority;
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

}
