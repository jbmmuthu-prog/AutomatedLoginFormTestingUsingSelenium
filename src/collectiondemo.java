import java.util.ArrayList;

public class collectiondemo {

public static void main(String[] args) { // TODO Auto-generated method stub

int a[] ={ 4,5,5,5,4,6,6,9,4}; // Print unique number from the list- Amazon  
//print the string in reverse 
ArrayList<Integer>ab =new ArrayList<Integer>(); 
for(int i=0;i<a.length;i++) 
{ 
	int k=0; 
	if(!ab.contains(a[i])) 
	{ 
		ab.add(a[i]);
		k++; 
		for(int j=i+1;j<a.length;j++) 
		{ if(a[i]==a[j]) 
		{ k++; 
		} } 
		// System.out.println(a[i]); 
		//System.out.println(k); if(k==1) 
		System.out.println(a[i]+"is unique number"); 
		} 
}

int j=20;
do {
	j++;
	System.out.println(j);
}
while(j>30);

int k=0;
while(k<10)
{
	System.out.println(k);
	k++;
}
/*int d=1;
for (int b=0;b<4;b++)
{
	for(int c=0;c<4-b;c++)
	{
		System.out.print(d);
		System.out.print("\t");
		d++;
		System.out.print("");		
	}
	System.out.println("");
}*/
/*
int d=1;
for (int b=1;b<5;b++)
{
	for(int c=1;c<=b;c++)
	{
		System.out.print(d);
		System.out.print("\t");
		d++;
		System.out.print("");
		
	}
	System.out.println("");
}*/
/*
for (int b=1;b<5;b++)
{
	for(int c=1;c<=b;c++)
	{
		System.out.print(c);
		System.out.print("\t");
	
		System.out.print("");
		
	}
	System.out.println("");
}*/

int d=3;
for (int b=0;b<3;b++)
{
	
	for(int c=0;c<=b;c++)
	{		
		System.out.print(d);
		System.out.print("\t");	
		d++;
		d++;
		d++;
	//	System.out.print("");
		
	}
	System.out.println("");
}


}
	
}

