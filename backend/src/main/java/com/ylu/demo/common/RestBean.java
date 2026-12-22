package com.ylu.demo.common;

import java.util.List;
import java.util.Map;
import java.util.Objects;

//管理端分页返回的数据
public class RestBean {
    private List<?> data;//保存返回当前数据
    private Long total;//返回查询总记录数
    private String msg;//返回消息

    public RestBean() {
        super();
    }

    public RestBean(List<?> data, Long total, String msg) {
        super();
        this.data = data;
        this.total = total;
        this.msg = msg;
    }

    public List<?> getData() {
        return data;
    }

    public void setData(List<?> data) {
        this.data = data;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RestBean restBean)) return false;
        return Objects.equals(getData(), restBean.getData()) && Objects.equals(getTotal(), restBean.getTotal()) && Objects.equals(getMsg(), restBean.getMsg());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getData(), getTotal(), getMsg());
    }

    @Override
    public String toString() {
        return "RestBean{" +
                "data=" + data +
                ", total=" + total +
                ", msg='" + msg + '\'' +
                '}';
    }
}
