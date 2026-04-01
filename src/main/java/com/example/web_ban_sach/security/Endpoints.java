package com.example.web_ban_sach.security;

public class Endpoints {

    public static final String front_end_host="http://localhost:3000";

    public static final String[] PUBLIC_GET_ENDPOINTS = {
            "/sach",
            "/sach/**",
            "/hinh-anh",
            "/hinh-anh/**",
            "/nguoi-dung/search/existsByTenDangNhap/**",
            "/nguoi-dung/search/existsByEmail/**",
            "/tai-khoan/kich-hoat",
    };

    public static final String[] PUBLIC_POST_ENDPOINTS = {
            "/tai-khoan/dang-ky",
            "/tai-khoan/dang-nhap",
    };

    public static final String[] ADMIN_GET_ENDPOINTS = {
            "/nguoi-dung",
            "/nguoi-dung/**",
            "/admin/sach/da-xoa",          //123XoaTamThoi - Admin xem danh sách sách đã xóa tạm thời
    };

    public static final String[] ADMIN_POST_ENDPOINTS = {
            "/sach",
    };

    public static final String[] ADMIN_PUT_ENDPOINTS = { //123SuaSach
            "/sach/**",    //123SuaSach - Admin được phép PUT (sửa) sách
    }; //123SuaSach

    public static final String[] ADMIN_DELETE_ENDPOINTS = { //123SuaSach
            "/sach/**",    //123SuaSach - Admin được phép DELETE sách
            "/hinh-anh/**", //123SuaSach - Admin được phép DELETE ảnh
    }; //123SuaSach

    public static final String[] ADMIN_PATCH_ENDPOINTS = { //123XoaTamThoi
            "/admin/sach/*/xoa-tam-thoi",   //123XoaTamThoi - Admin xóa tạm thời sách
            "/admin/sach/*/khoi-phuc",      //123XoaTamThoi - Admin khôi phục sách
    }; //123XoaTamThoi
}

