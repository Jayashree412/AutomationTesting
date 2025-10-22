package basics;

public class WaitClass {

}

//implicit wait--The wait is applied for all elements.Under Test class(Base class)browser launched, maximize, login and sign in is clicked. It applies wait for all elements
//--But click is not yet carried out.for 10 elements we give 10sec for all 10 elements
//explicit wait--For particular element when a wait is provided.In Page class we provide this wait.WebDriverWait class is used here
//fluent wait--Polling time -Page class