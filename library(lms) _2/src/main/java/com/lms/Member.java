package com.lms;

public class Member {
	private int memberId;
	private String name;
	private int phone;
	private Card card;
	
	public int getMemberId() {
	    return memberId;
	}

	public void setMemberId(int memberId) {
	    this.memberId = memberId;
	}

	public String getName() {
	    return name;
	}

	public void setName(String name) {
	    this.name = name;
	}

	public int getPhone() {
	    return phone;
	}

	public void setPhone(int phone) {
	    this.phone = phone;
	}

	public Card getCard() {
	    return card;
	}

	public void setCard(Card card) {
	    this.card = card;
	}
	
	@Override
	public String toString() {
	    return "Member{" +
	            "memberId=" + memberId +
	            ", name='" + name + '\'' +
	            ", phone=" + phone +
	            ", card=" + card +
	            '}';
	}


	
	

}
