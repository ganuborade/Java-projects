package com.iosream;

import java.io.File;
import java.io.IOException;

public class CreateNewFiledemo 
{
	public static void main(String[] args) throws IOException {
//		File file=new File("F:\\ioStreamDemos\\new.txt");
//		file.createNewFile();                                //for creating new txt,pdf etc
//		
		File file=new File("F:\\ioStreamDemos\\new.txt");
		file.createNewFile();                                //for creating new folder+file or only foler etc
	}
}
