package com.singcontest.entity;

import java.io.Serializable;

public class PerformanceScoreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int participantId;

	private int songsId;

	private Double voiceSoundQuality;

	private Double rhythmTempo;

	private Double stagePresence;

	private SongsEntity songsEntity;

	private ParticipantsEntity participantsEntity;

	public int getParticipantId() {
		return participantId;
	}

	public void setParticipantId(int participantId) {
		this.participantId = participantId;
	}

	public int getSongsId() {
		return songsId;
	}

	public void setSongsId(int songsId) {
		this.songsId = songsId;
	}

	public Double getVoiceSoundQuality() {
		return voiceSoundQuality;
	}

	public void setVoiceSoundQuality(Double voiceSoundQuality) {
		this.voiceSoundQuality = voiceSoundQuality;
	}

	public Double getRhythmTempo() {
		return rhythmTempo;
	}

	public void setRhythmTempo(Double rhythmTempo) {
		this.rhythmTempo = rhythmTempo;
	}

	public Double getStagePresence() {
		return stagePresence;
	}

	public void setStagePresence(Double stagePresence) {
		this.stagePresence = stagePresence;
	}

	public SongsEntity getSongsEntity() {
		return songsEntity;
	}

	public void setSongsEntity(SongsEntity songsEntity) {
		this.songsEntity = songsEntity;
	}

	public ParticipantsEntity getParticipantsEntity() {
		return participantsEntity;
	}

	public void setParticipantsEntity(ParticipantsEntity participantsEntity) {
		this.participantsEntity = participantsEntity;
	}

	@Override
	public String toString() {
		return "PerformanceScoreEntity{" +
			(participantId != 0 ? "participantId=" + participantId + "," : "") +
			(songsId != 0 ? "songsId=" + songsId + "," : "") +
			(voiceSoundQuality != null ? " voiceSoundQuality=" + voiceSoundQuality + "," : "") +
			(rhythmTempo != null ? " rhythmTempo=" + rhythmTempo + "," : "") +
			(stagePresence != null ? " stagePresence=" + stagePresence + "," : "") +
			(songsEntity != null ? " songsEntity=" + songsEntity + "," : "") +
			(participantsEntity != null ? " participantsEntity=" + participantsEntity + "," : "") +
			"}";
	}

}