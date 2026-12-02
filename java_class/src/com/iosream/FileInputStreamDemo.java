package com.iosream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileInputStreamDemo 
{
	public static void main(String[] args) throws IOException {
		
		try {
			File file=new File("F:\\ioStreamDemos\\fileInputStream.txt");
			
//			FileInputStream fis=new FileInputStream(file);
//			int ch;
//			while((ch=fis.read())!=-1)
//			{
//				System.out.print((char)ch);
//			}
//			fis.close();
			
			FileOutputStream fos=new FileOutputStream(file,true);
//			fos.write('A');
			String s="Hello World";
			byte[]a=s.getBytes();
			fos.write(a);
			System.out.println("Success");
			fos.close();
			
			
		} catch (FileNotFoundException e) {
		
			e.printStackTrace();
		}
	}

}
