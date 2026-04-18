package com.example.e4.rcp.parts;

import java.util.Arrays;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;

import org.eclipse.e4.ui.di.Focus;
import org.eclipse.e4.ui.di.Persist;
import org.eclipse.e4.ui.model.application.ui.basic.MPart;
import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.widgets.TextFactory;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;

public class SamplePart {

	private TableViewer tableViewer;

	@Inject
	private MPart part;

	@PostConstruct
	public void createComposite(Composite parent) {
		parent.setLayout(new GridLayout(1, false));

		TextFactory.newText(SWT.BORDER) //
				.message("Enter text to mark part as dirty") //
				.onModify(e -> part.setDirty(true)) //
				.layoutData(new GridData(GridData.FILL_HORIZONTAL))//
				.create(parent);

		tableViewer = new TableViewer(parent);

		tableViewer.setContentProvider(ArrayContentProvider.getInstance());
		tableViewer.setInput(createInitialDataModel());
		tableViewer.getTable().setLayoutData(new GridData(GridData.FILL_BOTH));
	}

	@Focus
	public void setFocus() {
		tableViewer.getTable().setFocus();
	}

	@Persist
	public void save() {
		part.setDirty(false);
	}

	private List<String> createInitialDataModel() {
		return
				Arrays.asList(
					    "Juan Pérez García",
					    "María López González",
					    "Carlos Rodríguez Martínez",
					    "Ana Sánchez Torres",
					    "Luis Ramírez Flores",
					    "Laura Castillo Rivera",
					    "Pedro Hernández Díaz",
					    "Carmen Cruz Morales",
					    "José García López",
					    "Sofia Torres Ramírez",
					    "Miguel Ángel Fernández",
					    "Isabel Díaz Castro",
					    "Francisco Gómez Ruiz",
					    "Elena Vázquez Santos",
					    "Carlos Mendoza Silva",
					    "Patricia Peña Ortega",
					    "Antonio Jiménez Romero",
					    "Claudia Herrera Aguilar",
					    "Daniel Flores Delgado",
					    "Andrea Salas Núñez",
					    "Alberto Romero Castillo",
					    "Natalia Ríos Vega",
					    "Ricardo Bautista",
					    "Adriana Moya Vargas",
					    "Sergio Sandoval",
					    "Gabriela Luna Bautista",
					    "Fernando Navarro",
					    "Valentina Pinto Fuentes",
					    "Eduardo Miranda",
					    "Daniela León Guardado",
					    "Jorge Santamaría",
					    "Carolina Lara Estrada",
					    "Ricardo Acosta",
					    "Fernanda Miranda Torres",
					    "Roberto Farías",
					    "Paula Ibarra Soto",
					    "Gustavo Medina",
					    "Claudia Segura Flores",
					    "Víctor Manuel",
					    "Cristina Alfaro Rivera",
					    "Eduardo Campos",
					    "Sandra Urquiza Paz",
					    "Andrés Paredes",
					    "Liliana Galdames Rojas",
					    "Javier Escobedo",
					    "Verónica Tapia Quezada",
					    "Fernando Astorga",
					    "Marcela Garay Fuentes",
					    "Rodrigo Alarcón"
					);
	}
}