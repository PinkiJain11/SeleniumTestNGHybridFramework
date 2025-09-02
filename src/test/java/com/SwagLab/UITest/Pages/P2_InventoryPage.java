package com.SwagLab.UITest.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P2_InventoryPage 
{

	//Encapsulation : Private Data +Public Methods
	private WebDriver driver;
	
	//constructor	
	public P2_InventoryPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators 
	//select all products
	@FindBy(xpath="//div[@class ='inventory_item_name ']")
	List<WebElement> products;
	
	@FindBy(id="add-to-cart-sauce-labs-bike-light")
	private WebElement addToCartBtn;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	private WebElement cartOption;
	
	
	//actions
	public int getProductCount()
	{
		return products.size();
	}
	
	public P2_InventoryPage addProductToCart(String pname)
	{
		for(WebElement i:products)
		{
			if(i.getText().contains(pname))
			{
				i.click();
				System.out.println("Product is found " + pname);
				break;
			}
		}
		addToCartBtn.click();
		return this;
	}
	 
	public P3_CartPage launchCartPage()
	{
		cartOption.click();
		return new P3_CartPage();
	}
	
}

