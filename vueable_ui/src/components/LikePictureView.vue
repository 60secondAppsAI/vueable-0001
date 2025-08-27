<template> 


    <div>
        <div class="row card-container">
            <div class="col like-card" v-for="like in likes" :key="like.likeId">
                <div class="like-info">
                
                         <div class="like-image">
                            <img :src="require('@/assets/a01.png')" alt="Like image" class="like-img" />
                        </div>

        		<div class="like-name"><a :href="'#like/' +  like.likeId"  target="_blank" class="like-link">{{ like.likedDate }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        likes: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.like-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.like-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.like-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.like-info {
    margin-top: 0px;
}

.like-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.like-details p {
    margin-top: 0px;
    text-align: left;
}

.like-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.like-image {
	height: 200px;

}

.like-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
