
package com.ps.moviebooking.entity;

import javax.persistence.*;

@Entity
@Table(name = "theatres")
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String city;

    @ManyToOne
    @JoinColumn(name = "partner_id")
    private TheatrePartner partner;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public TheatrePartner getPartner() {
		return partner;
	}

	public void setPartner(TheatrePartner partner) {
		this.partner = partner;
	}
    
}