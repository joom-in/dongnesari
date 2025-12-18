package com.dongnesari.comm.member.dto;

import java.util.List;

public class KakaoGeoResponse {
    public List<Document> documents;

    public static class Document {
        public String x; // 경도
        public String y; // 위도
        public String address_name;
    }
}
