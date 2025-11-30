package com.example.lab5.controller;

import com.example.lab5.model.PerspectiveListModel;
import com.example.lab5.model.PerspectiveModel;

import java.io.*;
import java.util.List;

/*
Contrôleur pour la liste des perspectives
 */
public class PerspectiveListController {
    private PerspectiveListModel perspectiveList;

    public PerspectiveListController(PerspectiveListModel perspectiveList) {
        this.perspectiveList = perspectiveList;
    }

    public void addPerspective(PerspectiveModel perspective) {
        perspectiveList.addPerspective(perspective);
    }

    public void removePerspective(PerspectiveModel perspective) {
        perspectiveList.removePerspective(perspective);
    }

    public PerspectiveModel getPerspectiveFromObject(PerspectiveModel perspective) {
        return perspectiveList.getPerspectiveFromObject(perspective);
    }

    public List<PerspectiveModel> getAllPerspectives() {
        return perspectiveList.getPerspectives();
    }

    public int getCount() {
        return perspectiveList.size();
    }

    public void serializePerspectiveList(File file){
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
            out.writeObject(perspectiveList);
            out.close();
            //System.out.println("Serialized data in /tmp/" + perspectiveName + ".ser");
        } catch (IOException i){
            i.printStackTrace();
        }
    }

    public PerspectiveListModel deserializePerspectiveList(File file){
        PerspectiveListModel deserializedPerspectiveList = null;
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file));
            deserializedPerspectiveList = (PerspectiveListModel) objectInputStream.readObject();
            objectInputStream.close();
        } catch (IOException ioe){
            ioe.printStackTrace();
        } catch (ClassNotFoundException cnfe){
            cnfe.printStackTrace();
            System.out.println("L'objet perspective n'a pas été trouvé!");
        }
        assert deserializedPerspectiveList != null;
        return deserializedPerspectiveList;
    }
}
