package com.pratikshat.exicom.services;

import java.io.OutputStream;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartFile;

import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;

public interface BtJobCardFileService {
    public void uploadFile(Long id,MultipartFile file,LoginUser user) throws BadRequestException,UnauthoriseException;
    public Map<String,Object> getFilesByJobCardId(Long id,LoginUser user ) throws BadRequestException,UnauthoriseException;

    public void downLoadFile(Long id,HttpServletResponse response,LoginUser user) throws BadRequestException,UnauthoriseException;
}
