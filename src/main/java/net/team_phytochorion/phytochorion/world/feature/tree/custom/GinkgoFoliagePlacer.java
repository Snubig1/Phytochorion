package net.team_phytochorion.phytochorion.world.feature.tree.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.team_phytochorion.phytochorion.block.PhytochorionBlocks;
import net.team_phytochorion.phytochorion.world.feature.tree.PhytochorionFoliagePlacers;

import static java.lang.Math.max;

public class GinkgoFoliagePlacer  extends FoliagePlacer {
    public static final Codec<GinkgoFoliagePlacer> CODEC = RecordCodecBuilder.create((placer) ->
            foliagePlacerParts(placer).apply(placer, GinkgoFoliagePlacer::new));

    public GinkgoFoliagePlacer(IntProvider pRadius, IntProvider pOffset) {
        super(pRadius, pOffset);
    }

    @Override
    protected FoliagePlacerType<?> type() {return PhytochorionFoliagePlacers.GINKGO_FOLIAGE_PLACER.get();}

    static final int[] diagonalLenMap = {1, 2, 3, 3, 2, 1};
    static final Direction[] directionMap = {
            Direction.NORTH,
            Direction.EAST,
            Direction.SOUTH,
            Direction.WEST
    };

    @Override
    protected void createFoliage(LevelSimulatedReader pLevel, FoliageSetter pBlockSetter, RandomSource pRandom, TreeConfiguration pConfig, int pMaxFreeTreeHeight, FoliageAttachment pAttachment, int pFoliageHeight, int pFoliageRadius, int pOffset) {
        int branchLen;

        if (pAttachment.radiusOffset() == 100)
        {
            tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(pRandom.nextInt(0,2),2, pRandom.nextInt(0,2)));

            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,1, 0), Direction.EAST, 2, 0f, 0f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,1, 1), Direction.EAST, 2, 0f, 0f);

            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-1,0, 0), Direction.EAST, 4, 0f, 0f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-1,0, 1), Direction.EAST, 4, 0f, 0f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,0, -1), Direction.EAST, 2, 0f, 0f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,0, 2), Direction.EAST, 2, 0f, 0f);

            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-2,-1, 0), Direction.EAST, 6, 0.25f, 0.4f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-2,-1, 1), Direction.EAST, 6, 0.25f, 0.4f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-1,-1, -1), Direction.EAST, 4, 0.25f, 0.4f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(-1,-1, 2), Direction.EAST, 4, 0.25f, 0.4f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,-1, -2), Direction.EAST, 2, 0.25f, 0.4f);
            placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().offset(0,-1, 3), Direction.EAST, 2, 0.25f, 0.4f);
/*
            int leafDiagonalAmount = pRandom.nextInt(2, 5);
            int leeafDiagonalPos;
            int leeeafDiagonalLen;
            Direction leeeeafDiagonalDirection;
            for (int i = 0; i <= leafDiagonalAmount; i++){
                leeafDiagonalPos = pRandom.nextInt(0, 6);
                leeeafDiagonalLen = pRandom.nextInt(0, diagonalLenMap[leeafDiagonalPos]+1);
                leeeeafDiagonalDirection = Util.getRandom(directionMap, pRandom);
                System.out.println(leeafDiagonalPos);
                System.out.println(leeeafDiagonalLen);
                System.out.println(leeeeafDiagonalDirection);
                for (int i2 = pRandom.nextInt(max(diagonalLenMap[leeafDiagonalPos]-leeeafDiagonalLen, 1)); i2 <= leeeafDiagonalLen; i2++){
                    tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, pAttachment.pos().above(i2+5).relative(leeeeafDiagonalDirection, 3-i2).relative(leeeeafDiagonalDirection.getClockWise(), leeafDiagonalPos-3));
                    System.out.println(i2);
                }
                System.out.println("________________________");
            }*/
            return;
        }


        boolean topBranch = pAttachment.radiusOffset() >= 10;

        int horisontalPos = pAttachment.radiusOffset() - (topBranch ? 10 : 0);
        Direction direction = directionMap[horisontalPos / 2];
        int handedness = (horisontalPos % 2) * 2 -1;

        if (topBranch) branchLen =  pRandom.nextInt(2, 4);
        else branchLen =  pRandom.nextInt(3, 6);

        BlockPos currentPos;
        int offsetAngle = pRandom.nextInt(-1, 3);
        int offsetCumulative = offsetAngle;
        float veritacalOffsetAngle = MapRandomFloat(pRandom.nextFloat(), -0.45F, 0.65F);
        int topLeafLenR = pRandom.nextInt(2, branchLen+1);
        int topLeafLenL = pRandom.nextInt(2, branchLen+1);
        int topLeafOffsetR = pRandom.nextInt(0, branchLen-topLeafLenR+1);
        int topLeafOffsetL = pRandom.nextInt(0, branchLen-topLeafLenL+1);
        for (int currentBranchProgress = 0; currentBranchProgress < branchLen; currentBranchProgress++)

        {
            currentPos = pAttachment.pos().above((int)(veritacalOffsetAngle * (currentBranchProgress+1))).relative(direction, currentBranchProgress).relative(direction.getClockWise(), handedness * (offsetCumulative/2));
            if (placeLog(pLevel, pBlockSetter, currentPos, pConfig.trunkProvider.getState(pRandom, pAttachment.pos()), direction)) {
                placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, currentPos.relative(direction.getClockWise(),(currentBranchProgress > 0? -2: -1)), direction.getClockWise(), (currentBranchProgress > 0? 5: 3), 0.4f, 0.25f);

                placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, currentPos.above().relative(direction.getClockWise(),((currentBranchProgress > topLeafOffsetL && currentBranchProgress <= topLeafOffsetL+topLeafLenL)? -1: 0)), direction.getClockWise(), 1 + ((currentBranchProgress > topLeafOffsetL && currentBranchProgress <= topLeafOffsetL+topLeafLenL)? 1: 0) + ((currentBranchProgress > topLeafOffsetR && currentBranchProgress <= topLeafOffsetL+topLeafLenR)? 1: 0), 0, 0);

                if ((offsetCumulative - offsetAngle)/2 != (offsetCumulative)/2){
                    if ((int)(veritacalOffsetAngle*currentBranchProgress) > (int)(veritacalOffsetAngle*(currentBranchProgress+1))){
                        tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, currentPos.above().relative(direction.getClockWise(), ((offsetCumulative - offsetAngle)/2 - offsetCumulative/2)*handedness));
                    }
                    else if ((int)(veritacalOffsetAngle*currentBranchProgress) < (int)(veritacalOffsetAngle*(currentBranchProgress+1))){
                        tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, currentPos.relative(direction, -1));

                    }
                }


                if (currentBranchProgress == 0) {
                    tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, currentPos.relative(direction, -1));
                    placeLog(pLevel, pBlockSetter, currentPos.below(), pConfig.trunkProvider.getState(pRandom, currentPos), Direction.DOWN);
                }
                if (currentBranchProgress == branchLen-1) {
                    tryPlaceLeaf(pLevel, pBlockSetter, pRandom, pConfig, currentPos.above(1).relative(direction));
                    placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, currentPos, direction, pRandom.nextInt(3,5), 0.4f, 0.25f);
                    placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, currentPos.relative(direction.getClockWise(), 1), direction, pRandom.nextInt(2,4), 0.4f, 0.25f);
                    placeLeavesRow(pLevel, pBlockSetter, pRandom, pConfig, currentPos.relative(direction.getClockWise(), -1), direction, pRandom.nextInt(2,4), 0.4f, 0.25f);
                }

            }else break;
            offsetAngle = Math.max(-1 ,Math.min(2 ,offsetAngle + pRandom.nextInt(-1, 2)));
            offsetCumulative += offsetAngle;
        }

    }

    @Override
    public int foliageHeight(RandomSource pRandom, int pHeight, TreeConfiguration pConfig) {
        return 0;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource pRandom, int pLocalX, int pLocalY, int pLocalZ, int pRange, boolean pLarge) {
        return false;
    }

    private static float MapRandomFloat(float value, float bound_1, float bound_2){
        return value * (bound_2 - bound_1) + bound_1;
    }

    private boolean placeLog(LevelSimulatedReader pLevel, FoliageSetter pBlockSetter, BlockPos pPos, BlockState pBlock, Direction pDirection){
        if (!TreeFeature.validTreePos(pLevel, pPos)) {
            return false;
        }
        pBlockSetter.set(pPos, pBlock.trySetValue(RotatedPillarBlock.AXIS, pDirection.getAxis()));
        return true;
    }

    private void placeLeavesRow(LevelSimulatedReader pLevel, FoliagePlacer.FoliageSetter pFoliageSetter, RandomSource pRandom, TreeConfiguration pTreeConfiguration, BlockPos pPos, Direction pDirection, int pLength, float pDroopChance, float pDroopExtensionChance){
        BlockPos.MutableBlockPos mutableBlockPos = pPos.mutable();

        for (int i = 0; i < pLength; ++i){
            if (tryPlaceLeaf(pLevel, pFoliageSetter, pRandom, pTreeConfiguration, mutableBlockPos) && pRandom.nextFloat() <= pDroopChance){
                if (tryPlaceLeaf(pLevel, pFoliageSetter, pRandom, pTreeConfiguration, mutableBlockPos.below()) && pRandom.nextFloat() <= pDroopExtensionChance){
                    tryPlaceLeaf(pLevel, pFoliageSetter, pRandom, pTreeConfiguration, mutableBlockPos.below(2));
                }
            }
            mutableBlockPos.move(pDirection);
        }
    }
}
