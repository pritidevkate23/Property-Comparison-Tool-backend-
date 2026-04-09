package org.techhub.model;

import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class PropertyModel 
{
	private int pid;
	private String name;
	private String address;
	private boolean status;
}
