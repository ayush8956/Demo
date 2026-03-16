package com.nt.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="PRODUCT")
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor

public class Product{
	@Id
	@Column(name="prodId")
	@SequenceGenerator(name="gen1", sequenceName="CNO_SEQ", initialValue=101, allocationSize=1)
	@GeneratedValue(generator="gen1", strategy=GenerationType.SEQUENCE)
	private Integer prodId;
	
	@NonNull
	@Column(name="NAME", length=20)
	private String name;
	
	@NonNull
	@Column(name="PRICE")
	//@Transient     not stored in database only used in java
	private Double price;
	
	@NonNull
	@Column(name="QUANTITY")
	private Integer quantity;
}
