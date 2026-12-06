// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.sakura.v2612.items;

import java.util.ArrayDeque;
import java.util.Objects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Identity-bound invocation state shared by migrated Item callbacks and the ItemStack target Mixin. */
public final class LegacyItemHitFrames {
    private static final ThreadLocal<ArrayDeque<Frame>> FRAMES = new ThreadLocal<>();

    private LegacyItemHitFrames() {}

    public static Frame open(ItemStack stack, Item initialItem) {
        Objects.requireNonNull(stack, "stack");
        Objects.requireNonNull(initialItem, "initialItem");
        ArrayDeque<Frame> frames = FRAMES.get();
        if (frames == null) {
            frames = new ArrayDeque<>();
            FRAMES.set(frames);
        }
        Frame frame = new Frame(stack, initialItem);
        frames.push(frame);
        return frame;
    }

    public static void activate(ItemStack stack, Item item) {
        Frame frame = current(stack);
        if (frame != null && frame.initialItem == item) frame.active = true;
    }

    public static boolean active(ItemStack stack) {
        Frame frame = current(stack);
        return frame != null && frame.active;
    }

    public static void close(Frame expected) {
        ArrayDeque<Frame> frames = FRAMES.get();
        if (frames == null || frames.peek() != expected) {
            throw new IllegalStateException("Item hit frames closed out of order");
        }
        frames.pop();
        if (frames.isEmpty()) FRAMES.remove();
    }

    static int frameDepth() {
        ArrayDeque<Frame> frames = FRAMES.get();
        return frames == null ? 0 : frames.size();
    }

    private static Frame current(ItemStack stack) {
        ArrayDeque<Frame> frames = FRAMES.get();
        if (frames == null) return null;
        Frame frame = frames.peek();
        return frame != null && frame.stack == stack ? frame : null;
    }

    public static final class Frame {
        private final ItemStack stack;
        private final Item initialItem;
        private boolean active;

        private Frame(ItemStack stack, Item initialItem) {
            this.stack = stack;
            this.initialItem = initialItem;
        }
    }
}
