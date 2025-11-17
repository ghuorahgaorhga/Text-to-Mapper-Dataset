package com.store1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TracksEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private int albumId;

	private int mediaTypeId;

	private int genreId;

	private String composer;

	private int milliseconds;

	private int bytes;

	private Double unitPrice;

	private MediaTypesEntity mediaTypesEntity;

	private GenresEntity genresEntity;

	private AlbumsEntity albumsEntity;

	private ArrayList<InvoiceLinesEntity> invoiceLinesList;

	private ArrayList<PlaylistsEntity> playlistsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public MediaTypesEntity getMediaTypesEntity() {
		return mediaTypesEntity;
	}

	public void setMediaTypesEntity(MediaTypesEntity mediaTypesEntity) {
		this.mediaTypesEntity = mediaTypesEntity;
	}

	public GenresEntity getGenresEntity() {
		return genresEntity;
	}

	public void setGenresEntity(GenresEntity genresEntity) {
		this.genresEntity = genresEntity;
	}

	public AlbumsEntity getAlbumsEntity() {
		return albumsEntity;
	}

	public void setAlbumsEntity(AlbumsEntity albumsEntity) {
		this.albumsEntity = albumsEntity;
	}

	public ArrayList<InvoiceLinesEntity> getInvoiceLinesList() {
		return invoiceLinesList;
	}

	public void setInvoiceLinesList(ArrayList<InvoiceLinesEntity> invoiceLinesList) {
		this.invoiceLinesList = invoiceLinesList;
	}

	public ArrayList<PlaylistsEntity> getPlaylistsList() {
		return playlistsList;
	}

	public void setPlaylistsList(ArrayList<PlaylistsEntity> playlistsList) {
		this.playlistsList = playlistsList;
	}

	@Override
	public String toString() {
		return "TracksEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(albumId != 0 ? "albumId=" + albumId + "," : "") +
			(mediaTypeId != 0 ? "mediaTypeId=" + mediaTypeId + "," : "") +
			(genreId != 0 ? "genreId=" + genreId + "," : "") +
			(composer != null ? " composer=" + composer + "," : "") +
			(milliseconds != 0 ? "milliseconds=" + milliseconds + "," : "") +
			(bytes != 0 ? "bytes=" + bytes + "," : "") +
			(unitPrice != null ? " unitPrice=" + unitPrice + "," : "") +
			(mediaTypesEntity != null ? " mediaTypesEntity=" + mediaTypesEntity + "," : "") +
			(genresEntity != null ? " genresEntity=" + genresEntity + "," : "") +
			(albumsEntity != null ? " albumsEntity=" + albumsEntity + "," : "") +
			(invoiceLinesList != null ? " invoiceLinesList=" + invoiceLinesList + "," : "") +
			(playlistsList != null ? " playlistsList=" + playlistsList + "," : "") +
			"}";
	}

}