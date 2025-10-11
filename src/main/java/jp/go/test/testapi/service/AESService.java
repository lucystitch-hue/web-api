/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */
//package jp.go.test.testapi.service;
//import java.net.URLDecoder;
//
//import javax.crypto.Cipher;
//import javax.crypto.spec.SecretKeySpec;
//
//import org.apache.commons.codec.binary.Base64;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class AESService {
//	
//	@Value("${encrypt.algorithm}")
//    private String encryptAlgorithm;
//
//    @Value("${encrypt.charset}")
//    private String encryptCharset;
//
//    @Value("${encrypt.key}")
//    private String encrypyKey;
//
//    public String encrypt(String data) {
//		if (StringUtils.isBlank(data)) {
//			return data;
//		}
//		String retVal = null;
//		try {
//			SecretKeySpec key = new SecretKeySpec(encrypyKey.getBytes(encryptCharset), encryptAlgorithm);
//			Cipher cipher = Cipher.getInstance(encryptAlgorithm);
//			cipher.init(Cipher.ENCRYPT_MODE, key);
//			byte[] byteResult = cipher.doFinal(data.getBytes());
//			retVal = Base64.encodeBase64String(byteResult);
//		} catch (Exception e) {
//			return null;
//		}
//		return retVal;
//	}
//    
//    public String decrypt(String data){
//        if(StringUtils.isEmpty(data)){
//            return data;
//        }
//        String retVal = null;
//        try {
//            byte[] byteText = Base64.decodeBase64(data);
//            SecretKeySpec key = new SecretKeySpec(
//                    encrypyKey.getBytes(encryptCharset), encryptAlgorithm);
//            Cipher cipher = Cipher.getInstance(encryptAlgorithm);
//            cipher.init(Cipher.DECRYPT_MODE, key);
//            byte[] byteResult = cipher.doFinal(byteText);
//            retVal = new String(byteResult, encryptCharset);
//        } catch (Exception e) {
//        	return data+e;
//        }
//        return retVal;
//    }
//    
//    public static String encrypttest(String data) {
//        if (StringUtils.isBlank(data)) {
//            return data;
//        }
//        String retVal = null;
//        try {
//            SecretKeySpec key = new SecretKeySpec("SQu9JF9WexcnKzWN".getBytes("utf-8"), "AES");
//            Cipher cipher = Cipher.getInstance("AES");
//            cipher.init(Cipher.ENCRYPT_MODE, key);
//            byte[] byteResult = cipher.doFinal(data.getBytes());
//            retVal = Base64.encodeBase64String(byteResult);
//        } catch (Exception e) {
//        	return data+e;
//        }
//        return retVal;
//    }
//    
//    public static String decrypttest(String data){
//        if(StringUtils.isEmpty(data)){
//        	return data;
//        }
//        String retVal = null;
//        try {
//            byte[] byteText = Base64.decodeBase64(data);
//            SecretKeySpec key = new SecretKeySpec(
//                    "SQu9JF9WexcnKzWN".getBytes("utf-8"), "AES");
//            Cipher cipher = Cipher.getInstance("AES");
//            cipher.init(Cipher.DECRYPT_MODE, key);
//            byte[] byteResult = cipher.doFinal(byteText);
//            retVal = new String(byteResult, "utf-8");
//        } catch (Exception e) {
//        	return null;
//        }
//        return retVal;
//    }
//    public static void main(String[] args) throws Exception {
////        String userIdDecode = decrypt(URLDecoder.decode(userId, "UTF-8"));
//        String value ="UJpxzECbUznaM4mQhdCL%252BcgVt%252BEky2k7y%252BV7utNmAcnGhLOeHoPnlKQdz26R3qhe";
//        System.out.println("defaul value need dec: "+value);
//        // dec
//        String decode1= URLDecoder.decode("", "UTF-8");
//        System.out.println("decode lan 1: "+decode1);
//        String decode2=URLDecoder.decode(decode1, "UTF-8");
//        System.out.println("decode lan 2: "+decode2);
//        String decrypt=decrypttest("3SCcHEawvQod1mcqyKfC87HzIu5kmYBGogEuYnvf35Q=");
//        System.out.println("decode AES: "+decrypt);
//        
//        //enc
//        String tk ="dannii12@mailinator.com";
//        String pass="1111Aaaa";
//        System.out.println("defaul value need encrypt: "+tk +"--"+ pass);
//        String encryt=encrypttest(tk);
//        String encryt2=encrypttest(pass);
//        String hpd = encrypttest("19860128");
//        String portcode = encrypttest("70000");
//        System.out.println("encrypt AES: "+encryt+"---"+ encryt2+"---"+hpd+"---"+portcode);
//        System.out.println("encrypt AES: \n"
//        		+ "iPatId1:\t"+encrypttest("00000069")+"\n"
//        		+ "iPatPars1:\t"+ encrypttest("1212"));
//        
//        String encode1="";
//        System.out.println(encode1);
//        String encode2="";
//        System.out.println(encode2);
//    }    
//}
