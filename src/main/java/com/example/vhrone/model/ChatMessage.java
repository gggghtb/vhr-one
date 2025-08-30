package com.example.vhrone.model;

import java.util.Date;

// 这个类不需要 @Component 或其他注解
public class ChatMessage {
    private String from;
    private String to;
    private String content;
    private Date createTime;

    // --- 以下是自动生成的 getter 和 setter ---
    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}