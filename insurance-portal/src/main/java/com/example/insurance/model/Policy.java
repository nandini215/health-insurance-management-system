package com.example.insurance.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="policydetail")
public class Policy {
	
	@Id
	private String Id;
	private String name;
	private String phone;
	private String email;
	private String amount;
	private int Gender;
	private int Race;
	private int RenalDiseaseIndicator;
	private int State;
	private int NoOfMonths_PartBCov;
	private int ChronicCond_KidneyDisease;
	private int ChronicCond_Cancer;
	private int ChronicCond_ObstrPulmonary;
	private int ChronicCond_Depression;
	private int ChronicCond_Diabetes;
	private int ChronicCond_IschemicHeart;
	private int ChronicCond_Osteoporasis;
	private int ChronicCond_rheumatoidarthritis;
	private int ChronicCond_stroke;
	private int PotentialFraud;

	
	
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getGender() {
		return Gender;
	}
	public void setGender(int gender) {
		Gender = gender;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public int getRace() {
		return Race;
	}
	public void setRace(int race) {
		Race = race;
	}
	public int getRenalDiseaseIndicator() {
		return RenalDiseaseIndicator;
	}
	public void setRenalDiseaseIndicator(int renalDiseaseIndicator) {
		RenalDiseaseIndicator = renalDiseaseIndicator;
	}
	public int getState() {
		return State;
	}
	public void setState(int state) {
		State = state;
	}
	public int getNoOfMonths_PartBCov() {
		return NoOfMonths_PartBCov;
	}
	public void setNoOfMonths_PartBCov(int noOfMonths_PartBCov) {
		NoOfMonths_PartBCov = noOfMonths_PartBCov;
	}
	public int getChronicCond_KidneyDisease() {
		return ChronicCond_KidneyDisease;
	}
	public void setChronicCond_KidneyDisease(int chronicCond_KidneyDisease) {
		ChronicCond_KidneyDisease = chronicCond_KidneyDisease;
	}
	public int getChronicCond_Cancer() {
		return ChronicCond_Cancer;
	}
	public void setChronicCond_Cancer(int chronicCond_Cancer) {
		ChronicCond_Cancer = chronicCond_Cancer;
	}
	public int getChronicCond_ObstrPulmonary() {
		return ChronicCond_ObstrPulmonary;
	}
	public void setChronicCond_ObstrPulmonary(int chronicCond_ObstrPulmonary) {
		ChronicCond_ObstrPulmonary = chronicCond_ObstrPulmonary;
	}
	public int getChronicCond_Depression() {
		return ChronicCond_Depression;
	}
	public void setChronicCond_Depression(int chronicCond_Depression) {
		ChronicCond_Depression = chronicCond_Depression;
	}
	public int getChronicCond_Diabetes() {
		return ChronicCond_Diabetes;
	}
	public void setChronicCond_Diabetes(int chronicCond_Diabetes) {
		ChronicCond_Diabetes = chronicCond_Diabetes;
	}
	public int getChronicCond_IschemicHeart() {
		return ChronicCond_IschemicHeart;
	}
	public void setChronicCond_IschemicHeart(int chronicCond_IschemicHeart) {
		ChronicCond_IschemicHeart = chronicCond_IschemicHeart;
	}
	public int getChronicCond_Osteoporasis() {
		return ChronicCond_Osteoporasis;
	}
	public void setChronicCond_Osteoporasis(int chronicCond_Osteoporasis) {
		ChronicCond_Osteoporasis = chronicCond_Osteoporasis;
	}
	public int getChronicCond_rheumatoidarthritis() {
		return ChronicCond_rheumatoidarthritis;
	}
	public void setChronicCond_rheumatoidarthritis(int chronicCond_rheumatoidarthritis) {
		ChronicCond_rheumatoidarthritis = chronicCond_rheumatoidarthritis;
	}
	public int getChronicCond_stroke() {
		return ChronicCond_stroke;
	}
	public void setChronicCond_stroke(int chronicCond_stroke) {
		ChronicCond_stroke = chronicCond_stroke;
	}
	public int getPotentialFraud() {
		return PotentialFraud;
	}
	public void setPotentialFraud(int potentialFraud) {
		PotentialFraud = potentialFraud;
	}
	

}
