package com.booleankey.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name="dataupload")
public class Dataupload {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private long id;	  
	    private String fileName;
	    private String keywords;
	    private String secretkey;
	    private String searchableIndex;
	    private String content;
	    
	    @Column(name = "keywordhash", length = 5000)
	    private String keywordhash;
	    
	    @ManyToOne (fetch = FetchType.LAZY)
	   	@JoinColumn(name="owner_id")
	   	private Dataowner  owner ;
	    
		public long getId() {
			return id;
		}
		public void setId(long id) {
			this.id = id;
		}
		public String getFileName() {
			return fileName;
		}
		public void setFileName(String fileName) {
			this.fileName = fileName;
		}
		public String getKeywords() {
			return keywords;
		}
		public void setKeywords(String keywords) {
			this.keywords = keywords;
		}
		public String getSecretkey() {
			return secretkey;
		}
		public void setSecretkey(String secretkey) {
			this.secretkey = secretkey;
		}
		public String getSearchableIndex() {
			return searchableIndex;
		}
		public void setSearchableIndex(String searchableIndex) {
			this.searchableIndex = searchableIndex;
		}
		public String getContent() {
			return content;
		}
		public void setContent(String content) {
			this.content = content;
		}
		public String getKeywordhash() {
			return keywordhash;
		}
		public void setKeywordhash(String keywordhash) {
			this.keywordhash = keywordhash;
		}
		public Dataowner getOwner() {
			return owner;
		}
		public void setOwner(Dataowner owner) {
			this.owner = owner;
		}

	    
	    
	    
}
