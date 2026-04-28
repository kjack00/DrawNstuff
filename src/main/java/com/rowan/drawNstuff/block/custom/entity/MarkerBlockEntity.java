package com.rowan.drawNstuff.block.custom.entity;


import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class MarkerBlockEntity extends BlockEntity{

    private int[] colors = new int[16*16];
    private int decay = 0;

    public MarkerBlockEntity( BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.MARKER_BE.get(), pos, blockState);
    }

    public int[] getColors() {
        return colors;
    }

    public void drawPx(int x, int y, int col){
        if (x >= 0 && x < 16 && y >= 0 && y < 16) {
            this.colors[y * 16 + x] = col;
            this.setChanged();

            if(level != null && !level.isClientSide){
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    }

    public boolean checkColor(){
        for (int color : colors){
            if(color != 0){
                return true;
            }
        }
        return false;
    }


    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putIntArray("colorlist", colors);

        //System.out.println("saved: " + this);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if(tag.contains("colorlist")){
            this.colors = tag.getIntArray("colorlist");
        }
        //System.out.println("loaded: " + this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public int getDecay(){
        return this.decay;
    }

    public void addDecay(int inc){
        this.decay += inc;
    }

    public void setDecay(int decay) {
        this.decay = decay;
    }

    //ima be honest here i did ask an llm about a bug that crashed the multy player im sorry yall i just really wanted it done ive spent so long on this
// I typed the code myself tho and it was mostly just moveing the methods from here to the ber

//
//    public ResourceLocation getTextureLocation() {
//        if (this.textureLocation == null) {
//            this.dynamicTexture = new DynamicTexture(this.nativeImage);
//            this.textureLocation = Minecraft.getInstance().getTextureManager().register("marker_tex_" + this.worldPosition.toShortString().replace(", ", "_"), this.dynamicTexture);
//        }
//        return this.textureLocation;
//    }
//
//    public void updateTexture() {
//        if (this.dynamicTexture != null) {
//            this.dynamicTexture.upload();
//        }
//    }
//
//    public void drawPx(int x, int y, int col){
//        this.nativeImage.setPixelRGBA(x, y, col);
//        this.updateTexture();
//        this.setChanged();
//    }
//
//
//
//
//

}

