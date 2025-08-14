package com.kh.chap02_tcp.run;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServerProgram {
	
	/*
	 * TCP(Transmission Control Protocoal)
	 * - 서버, 클라이언트 간의 1:1 소켓 통신
	 * - 데이터를 교환하기에 앞서 서버, 클라이언트가 연결 되어 있어야함! (서버가 먼저 실행되어 클라이언트의 요청 기다려야함)
	 * - 신뢰성 있는 데이터 전달 가능 
	 * 
	 * * 소켓(Socket)
	 * - 프로세스간의 통신을 담당
	 * - Input / OutputStream을 가지고 있음 (이 스트림을 통해 입출력이 이루어짐)
	 * 
	 * * Server Socket
	 * - 포트와 연결되어(bind) 외부의 요청을 기다리다 연결 요청이 들어오면 수락해줄 용도
	 *   수락 => 통신할 수 있는 Socket 생성
	 */
	
	
	
	// 서버용 프로그램 
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		BufferedReader br = null; // 입력용 보조 스트림
		PrintWriter pw = null; // 한줄씩 읽어오는 출력용 보조 스트림
		
		// 1) 포트번호 지정 ( 서버측에서 몇 번 포트로 통로를 열꺼냐)
		int port = 3000;
		
		// 2) Server Socket 객체 생성시 포트 결합(bind)
		// ServerSocket은 클라이언트의 연결 요청을 받아줄 용도의 소켓 
		
		ServerSocket server = null;
		try {
			server = new ServerSocket(port);
			
		// 3) 클라이언트로 부터 접속 요청이 올 때 까지 대기 상태
			
		System.out.println("클라이언트의 요청을 기다리고 있습니다.");
		
		// 4) 연결 요청이 오면 요청 수락 후 해당 클라이언트와 통신 할 수 있는 서버측 소켓 객체 생성
		Socket socket = server.accept(); // socket == 클라이언트와 통신할 수 있는 소켓 객체
		System.out.println(socket.getInetAddress() + "가 연결을 요청함...");
		
		// 5) 클라이언트와 입출력 스트림 생성(바이트 스트림으로 밖에 안됨 => 1byte) => 성능이 별로 안좋음
		// 6) 보조스트림을 통해서 성능 개선
		
		// 클라이언트로 부터 전달된 값을 한 줄 단위로 읽어들이기 위한 입력용 스트림
		
		// 입력용 스트림 => 1바이트 자리 바이트 스트림 문자스트림으로 변경해줌!! => 성능 더 좋게 보조스트림 끼기
		br = new BufferedReader(new InputStreamReader(socket.getInputStream())); // InputStreamReader를 통해 바이트스트림을 문자스트림으로 변환
		
		// 출력용 스트림 ( 클라이언트에게 값을 한 줄 단위로 출력할 수 있는 출력용 스트림)
		pw = new PrintWriter(socket.getOutputStream()); // OutputStream 을 넣어도 바이트를 문자로 변환
		// PrintWriter : 데이터 출력시 print(), println() 메소드 가지고 있는 보조 스트림
		
		
		while(true) {
			// 7) 스트림을 통해 읽고 쓰기
			// 클라이언트로 부터 전달된 메세지가 있을경우 서버측 읽어들일것임 (입력)
			String message = br.readLine();
			System.out.println("클라이언트로 부터 전달받은 메시지 : " + message);
		
		
			// 반대로 클라이언트에게 데이터 전달 (출력)
			System.out.print(socket.getInetAddress().getHostAddress() + "클라이언트에게 보낼 내용 : ");
			String sendMessage = sc.nextLine();
			
			pw.println(sendMessage); // 클라이언트에게 보낸다 => 출력
			pw.flush(); // 현재 스트림에 있는 데이터를 강제로 내보내주는 메소드
		}
		
		} catch (IOException e) {
			
			e.printStackTrace();
		}finally {
			
			
			try {
				
				// 8) 통신종료
				pw.close();
				br.close();
				
				
				server.close();
				
				
			} catch (IOException e) {
				
				e.printStackTrace();
			}
		}
	}
}