package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TrackEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int trackId;

	private String name;

	private int albumId;

	private int mediaTypeId;

	private int genreId;

	private String composer;

	private int milliseconds;

	private int bytes;

	private Double unitPrice;

	private ArrayList<InvoicelineEntity> invoicelineList;

	private ArrayList<PlaylistEntity> playlistList;

	private MediatypeEntity mediatypeEntity;

	private GenreEntity genreEntity;

	private AlbumEntity albumEntity;

	public int getTrackId() {
		return trackId;
	}

	public void setTrackId(int trackId) {
		this.trackId = trackId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAlbumId() {
		return albumId;
	}

	public void setAlbumId(int albumId) {
		this.albumId = albumId;
	}

	public int getMediaTypeId() {
		return mediaTypeId;
	}

	public void setMediaTypeId(int mediaTypeId) {
		this.mediaTypeId = mediaTypeId;
	}

	public int getGenreId() {
		return genreId;
	}

	public void setGenreId(int genreId) {
		this.genreId = genreId;
	}

	public String getComposer() {
		return composer;
	}

	public void setComposer(String composer) {
		this.composer = composer;
	}

	public int getMilliseconds() {
		return milliseconds;
	}

	public void setMilliseconds(int milliseconds) {
		this.milliseconds = milliseconds;
	}

	public int getBytes() {
		return bytes;
	}

	public void setBytes(int bytes) {
		this.bytes = bytes;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public ArrayList<InvoicelineEntity> getInvoicelineList() {
		return invoicelineList;
	}

	public void setInvoicelineList(ArrayList<InvoicelineEntity> invoicelineList) {
		this.invoicelineList = invoicelineList;
	}

	public ArrayList<PlaylistEntity> getPlaylistList() {
		return playlistList;
	}

	public void setPlaylistList(ArrayList<PlaylistEntity> playlistList) {
		this.playlistList = playlistList;
	}

	public MediatypeEntity getMediatypeEntity() {
		return mediatypeEntity;
	}

	public void setMediatypeEntity(MediatypeEntity mediatypeEntity) {
		this.mediatypeEntity = mediatypeEntity;
	}

	public GenreEntity getGenreEntity() {
		return genreEntity;
	}

	public void setGenreEntity(GenreEntity genreEntity) {
		this.genreEntity = genreEntity;
	}

	public AlbumEntity getAlbumEntity() {
		return albumEntity;
	}

	public void setAlbumEntity(AlbumEntity albumEntity) {
		this.albumEntity = albumEntity;
	}

	@Override
	public String toString() {
		return "TrackEntity{" +
			(trackId != 0 ? "trackId=" + trackId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(albumId != 0 ? "albumId=" + albumId + "," : "") +
			(mediaTypeId != 0 ? "mediaTypeId=" + mediaTypeId + "," : "") +
			(genreId != 0 ? "genreId=" + genreId + "," : "") +
			(composer != null ? " composer=" + composer + "," : "") +
			(milliseconds != 0 ? "milliseconds=" + milliseconds + "," : "") +
			(bytes != 0 ? "bytes=" + bytes + "," : "") +
			(unitPrice != null ? " unitPrice=" + unitPrice + "," : "") +
			(invoicelineList != null ? " invoicelineList=" + invoicelineList + "," : "") +
			(playlistList != null ? " playlistList=" + playlistList + "," : "") +
			(mediatypeEntity != null ? " mediatypeEntity=" + mediatypeEntity + "," : "") +
			(genreEntity != null ? " genreEntity=" + genreEntity + "," : "") +
			(albumEntity != null ? " albumEntity=" + albumEntity + "," : "") +
			"}";
	}

}