package com.ioex;

/*
 * 표준 입출력
 * 입력 -> System.in(키보드,마우스)
 * 출력 -> System.out(console)
 * 
 * System Class와 기본 출력 처리
 * 1. in out err (PrintStream)
 *    print()
 *    println()
 *    write() 메소드 - 화면 출력 시 버퍼에 담음
 *    따라서 system.out.flush() 메소드 호출
 *    단, byte 배열 사용시에는 autoflush() 메소드가 호출됨
 *    
 * 입출력시 주의 사항
 * 1. import java.io.*;
 * 2. 메소드 뒤에 throws IOException 반드시 기재해야함 (예외전가)
 */

/*
 * Buffer(버퍼)
 * - 입출력 데이터를 임시로 저장하는 메모리 공간
 * - 입출력 횟수를 줄여 효율성을 높임
 *
 * write()
 * - 바이트 단위로 데이터를 출력하는 메소드
 * - 데이터가 버퍼에 남아 있을 수 있음
 *
 * flush()
 * - 버퍼에 남아 있는 데이터를 출력 대상으로 내보냄
 *
 * Auto Flush
 * - 특정 조건에서 자동으로 flush()를 수행하는 기능
 * - System.out.write(10)
 * - System.out.write(arr)
 * - System.out.println("ABC")
 */

import java.io.IOException.*;
import java.io.*;
import java.util.*;

public class WirteEx {
	public static void main(String[] args) throws IOException {
		System.out.write(65);		
		System.out.flush(); // 버퍼에 있는 것을 출력해라
		System.out.println();
		System.out.printf("\n");
		
		byte[] by = { 'J', 'A', 'V', 'A' };
		System.out.write(by, 0, 4); // 바이트 배열을 사용하면 자동으로 비워짐
		
	}
}
