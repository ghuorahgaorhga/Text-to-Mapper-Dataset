package com.decorationcompetition.entity;

import java.io.Serializable;

public class RoundEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int roundId;

	private int memberId;

	private String decorationTheme;

	private int rankInRound;

	private MemberEntity memberEntity;

	public int getRoundId() {
		return roundId;
	}

	public void setRoundId(int roundId) {
		this.roundId = roundId;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getDecorationTheme() {
		return decorationTheme;
	}

	public void setDecorationTheme(String decorationTheme) {
		this.decorationTheme = decorationTheme;
	}

	public int getRankInRound() {
		return rankInRound;
	}

	public void setRankInRound(int rankInRound) {
		this.rankInRound = rankInRound;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	@Override
	public String toString() {
		return "RoundEntity{" +
			(roundId != 0 ? "roundId=" + roundId + "," : "") +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(decorationTheme != null ? " decorationTheme=" + decorationTheme + "," : "") +
			(rankInRound != 0 ? "rankInRound=" + rankInRound + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			"}";
	}

}