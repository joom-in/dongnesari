package com.dongnesari.comm.pic.vo;

public class PictureVO {
    private int picOrder;    // PIC_ORDER (PICTURE 테이블의 PK)
    private String picBundleId; // PIC_BUNDLE_ID (PICTURE 테이블의 컬럼)
    private String picDir;   // <<< PIC_DIR (PICTURE 테이블의 컬럼)

    // Getter and Setter for picOrder
    public int getPicOrder() { return picOrder; }
    public void setPicOrder(int picOrder) { this.picOrder = picOrder; }

    // Getter and Setter for picBundleId
    public String getPicBundleId() { return picBundleId; }
    public void setPicBundleId(String picBundleId) { this.picBundleId = picBundleId; }

    // Getter and Setter for picDir
    public String getPicDir() { return picDir; }
    public void setPicDir(String picDir) { this.picDir = picDir; }

    }
