package com;
import Exception.InvalidCustomerDataException;

public interface Admin {
	void Add_Customer() throws InvalidCustomerDataException;
    void View_All_Customers();
    void Update_Customer_Email() throws InvalidCustomerDataException;
    void Delete_Customer() throws InvalidCustomerDataException;
}