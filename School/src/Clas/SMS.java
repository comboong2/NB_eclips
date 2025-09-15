package Clas;

public class SMS {
	String send, receive, msgtext, time;
	
	public SMS() {
	}
	public SMS(String send, String receive) {
		this.send = send;
		this.receive = receive;
	}

	public SMS(String send, String receive, String msgtext, String time) {
		this.send = send;
		this.receive = receive;
		this.msgtext = msgtext;
		this.time = time;
	}

	public String setTime(String a) {
		return time = a;
	}
	public String getTime(String a) {
		return time;
	}

	public String getSend() {
		return send;
	}
	public void setSend(String send) {
		this.send = send;
	}
	public String getReceive() {
		return receive;
	}
	public void setReceive(String receive) {
		this.receive = receive;
	}
	public String getMsgtext() {
		return msgtext;
	}
	public void setMsgtext(String msgtext) {
		this.msgtext = msgtext;
	}
	public void print() {

	System.out.println("송신자 :"+send);
	System.out.println("시각 :"+time);
	System.out.println("메시지 :"+msgtext);
	}
	
		public static void main(String[] args) {
			SMS m1 = new SMS("010-555-2111","010-555-1111","Hi","03:10"), m2 = new SMS("010-555-1111","010-555-2111");
			m2.setTime("03:11");
			m2.setMsgtext("Hm..");
			m1.print();
			System.out.println("============================");
			m2.print();
		}
	}




