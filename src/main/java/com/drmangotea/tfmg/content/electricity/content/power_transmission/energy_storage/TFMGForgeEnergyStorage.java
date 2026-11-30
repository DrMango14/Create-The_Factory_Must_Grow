/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.electricity.content.power_transmission.energy_storage;


import net.neoforged.neoforge.energy.EnergyStorage;

public abstract class TFMGForgeEnergyStorage extends EnergyStorage {
    public TFMGForgeEnergyStorage(int capacity, int maxTransfer) {
        super(capacity, maxTransfer);

    }

    public void setMaxEnergyStorage(int max){
        this.capacity = max;
    }

    @Override
    public boolean canExtract() {
        return true;
    }


    @Override
    public boolean canReceive() {
        return true;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int oldAmount = this.energy;

        int extractedEnergy = super.extractEnergy(maxExtract, simulate);
        if(extractedEnergy != 0) {
            onEnergyChanged(maxExtract*-1,oldAmount);
        }
        return extractedEnergy;
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int oldAmount = this.energy;
        int receiveEnergy = super.receiveEnergy(maxReceive, simulate);
        if(receiveEnergy != 0) {
            onEnergyChanged(receiveEnergy,oldAmount);
        }



        return receiveEnergy;
    }

    public int setEnergy(int energy) {
        this.energy = energy;

        if(energy>0)
            onEnergyChanged(energy,this.energy);

        return 0;
    }

    public abstract void onEnergyChanged(int amount,int oldAmount);
}