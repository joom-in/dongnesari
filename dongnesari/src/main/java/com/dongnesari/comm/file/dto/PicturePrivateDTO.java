package com.dongnesari.comm.file.dto;

public class PicturePrivateDTO {

    private Integer picPrivateId;  // 시퀀스로 생성 → insert 시에는 필요 없음
    private Integer picOrder;      // 외래키: PICTURE.pic_order
    private byte[] picData;        // BLOB 데이터

    public Integer getPicPrivateId() {        return picPrivateId;    }
    public void setPicPrivateId(Integer picPrivateId) {        this.picPrivateId = picPrivateId;    }
    public Integer getPicOrder() {        return picOrder;    }
    public void setPicOrder(Integer picOrder) {        this.picOrder = picOrder;    }
    public byte[] getPicData() {        return picData;    }
    public void setPicData(byte[] picData) {        this.picData = picData;    }
}