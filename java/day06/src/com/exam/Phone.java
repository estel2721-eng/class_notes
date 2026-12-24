package com.exam;

/*  이름(name), 전번(tel)필드와 생성자를 가진 Phone 클래스를 작성하고, 
 *   실행은 아래와 같이 구현되도록 PhoneBook 클래스를 작성하시오. 
 *   
 *   결과 
 *   인원 수 : 
 *   이름과 전번 입력(빈칸없이) : 가길동 1111-1111
 *   이름과 전번 입력(빈칸없이) : 나길동 2222-1111
 *   이름과 전번 입력(빈칸없이) : 다길동 3333-1111
 *   저장되었습니다. 
 *   
 *   검색이름 : 라길동
 *   라길동은 없습니다. 
 *   검색이름 : 다길동 
 *   다길동의 전화번호는 3333-1111입니다. 
 *   검색이름 : 그만
 *   프로그램을 종료합니다. 
 *   
 *   *문자열과 문자열의 비교 -> equals() 메소드 사용
 *  
 */
public class Phone {

    private String name;
    private String tel;

    public Phone() {};

    public Phone(String name, String tel) {
        this.name = name;
        this.tel = tel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void show() {
        System.out.println(name + "의 전화번호는 " + tel + "입니다.");
    }
}

		

